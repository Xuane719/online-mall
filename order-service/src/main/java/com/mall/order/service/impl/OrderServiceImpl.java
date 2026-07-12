package com.mall.order.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.mall.common.exception.BusinessException;
import com.mall.common.result.ResultCode;
import com.mall.order.dto.OrderItemDTO;
import com.mall.order.entity.Order;
import com.mall.order.entity.OrderItem;
import com.mall.order.feign.PaymentFeignClient;
import com.mall.order.feign.UserFeignClient;
import com.mall.order.service.ProductFallbackService;
import com.mall.order.mapper.OrderItemMapper;
import com.mall.order.mapper.OrderMapper;
import com.mall.order.service.OrderService;
import io.seata.spring.annotation.GlobalTransactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderMapper orderMapper;
    private final OrderItemMapper orderItemMapper;
    private final UserFeignClient userFeignClient;
    private final ProductFallbackService productFallbackService;
    private final PaymentFeignClient paymentFeignClient;

    @Override
    @GlobalTransactional(name = "create-order", rollbackFor = Exception.class)
    @Transactional(rollbackFor = Exception.class)
    public Order createOrder(Long userId, String address, String orderToken,
                              List<OrderItemDTO> items) {
        // 幂等性检查：相同 orderToken 不能重复下单
        Long count = orderMapper.selectCount(
                new LambdaQueryWrapper<Order>().eq(Order::getOrderToken, orderToken));
        if (count > 0) {
            throw new BusinessException(ResultCode.ORDER_DUPLICATE);
        }

        // 验证用户存在
        try {
            userFeignClient.getProfile(userId);
        } catch (Exception e) {
            throw new BusinessException(ResultCode.USER_NOT_FOUND);
        }

        // 计算总金额 & 扣库存
        BigDecimal totalAmount = BigDecimal.ZERO;
        List<OrderItem> orderItems = new ArrayList<>();

        for (OrderItemDTO item : items) {
            // 获取商品真实信息
            Map<String, Object> productData;
            try {
                productData = productFallbackService.getProduct(item.getProductId());
            } catch (BusinessException be) {
                throw be;
            } catch (Exception e) {
                log.error("获取商品失败: productId={}", item.getProductId(), e);
                throw new BusinessException(ResultCode.PRODUCT_NOT_FOUND);
            }
            @SuppressWarnings("unchecked")
            Map<String, Object> data = (Map<String, Object>) productData.get("data");
            String productName = (String) data.get("name");
            BigDecimal productPrice = new BigDecimal(data.get("price").toString());

            // 扣库存
            try {
                productFallbackService.deductStock(item.getProductId(),
                        Map.of("quantity", item.getQuantity()));
            } catch (BusinessException be) {
                throw be;
            } catch (Exception e) {
                log.error("扣减库存失败: productId={}", item.getProductId(), e);
                throw new BusinessException(ResultCode.STOCK_INSUFFICIENT);
            }

            OrderItem orderItem = new OrderItem();
            orderItem.setProductId(item.getProductId());
            orderItem.setProductName(productName);
            orderItem.setProductPrice(productPrice);
            orderItem.setQuantity(item.getQuantity());
            orderItem.setTotalPrice(productPrice.multiply(BigDecimal.valueOf(item.getQuantity())));
            orderItems.add(orderItem);
            totalAmount = totalAmount.add(orderItem.getTotalPrice());
        }

        // 创建订单
        LocalDateTime now = LocalDateTime.now();
        Order order = new Order();
        order.setOrderNo(generateOrderNo());
        order.setUserId(userId);
        order.setTotalAmount(totalAmount);
        order.setStatus(0);
        order.setAddress(address);
        order.setOrderToken(orderToken);
        order.setCreateTime(now);
        order.setUpdateTime(now);
        orderMapper.insert(order);

        // 保存订单明细
        for (OrderItem item : orderItems) {
            item.setOrderId(order.getId());
            orderItemMapper.insert(item);
        }

        log.info("订单创建成功: orderId={}, orderNo={}", order.getId(), order.getOrderNo());
        return order;
    }

    @Override
    public List<Order> listOrders(Long userId, Integer status) {
        LambdaQueryWrapper<Order> wrapper = new LambdaQueryWrapper<Order>()
                .eq(Order::getUserId, userId);
        if (status != null) {
            wrapper.eq(Order::getStatus, status);
        }
        wrapper.orderByDesc(Order::getCreateTime);
        return orderMapper.selectList(wrapper);
    }

    @Override
    public Order getOrder(Long id) {
        Order order = orderMapper.selectById(id);
        if (order == null) {
            throw new BusinessException(ResultCode.ORDER_NOT_FOUND);
        }
        List<OrderItem> items = orderItemMapper.selectList(
                new LambdaQueryWrapper<OrderItem>().eq(OrderItem::getOrderId, id));
        order.setItems(items);
        return order;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void cancelOrder(Long id, Long userId) {
        Order order = orderMapper.selectById(id);
        if (order == null) {
            throw new BusinessException(ResultCode.ORDER_NOT_FOUND);
        }
        if (!order.getUserId().equals(userId)) {
            throw new BusinessException(ResultCode.FORBIDDEN);
        }
        if (order.getStatus() != 0) {
            throw new BusinessException(ResultCode.ORDER_STATUS_ERROR);
        }

        // 回滚库存
        List<OrderItem> items = orderItemMapper.selectList(
                new LambdaQueryWrapper<OrderItem>().eq(OrderItem::getOrderId, id));
        for (OrderItem item : items) {
            try {
                productFallbackService.rollbackStock(item.getProductId(),
                        Map.of("quantity", item.getQuantity()));
            } catch (Exception e) {
                log.error("回滚库存失败: productId={}", item.getProductId(), e);
            }
        }

        order.setStatus(2);
        order.setUpdateTime(LocalDateTime.now());
        orderMapper.updateById(order);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void payOrder(Long id, Long userId) {
        Order order = orderMapper.selectById(id);
        if (order == null) {
            throw new BusinessException(ResultCode.ORDER_NOT_FOUND);
        }
        if (!order.getUserId().equals(userId)) {
            throw new BusinessException(ResultCode.FORBIDDEN);
        }
        if (order.getStatus() != 0) {
            throw new BusinessException(ResultCode.ORDER_STATUS_ERROR);
        }

        // 调用支付服务创建支付记录
        paymentFeignClient.createPayment(Map.of(
                "orderId", id,
                "userId", userId,
                "amount", order.getTotalAmount(),
                "payMethod", "ALIPAY"));

        order.setStatus(1);
        order.setUpdateTime(LocalDateTime.now());
        orderMapper.updateById(order);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteOrder(Long id, Long userId) {
        Order order = orderMapper.selectById(id);
        if (order == null) {
            throw new BusinessException(ResultCode.ORDER_NOT_FOUND);
        }
        if (!order.getUserId().equals(userId)) {
            throw new BusinessException(ResultCode.FORBIDDEN);
        }
        // 先删订单明细，再删订单
        orderItemMapper.delete(new LambdaQueryWrapper<OrderItem>().eq(OrderItem::getOrderId, id));
        orderMapper.deleteById(id);
        log.info("订单删除成功: orderId={}", id);
    }

    private String generateOrderNo() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"))
                + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
    }
}

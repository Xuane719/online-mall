package com.mall.order.service;

import com.mall.order.dto.OrderItemDTO;
import com.mall.order.entity.Order;
import java.util.List;

public interface OrderService {
    Order createOrder(Long userId, String address, String orderToken,
                      List<OrderItemDTO> items);
    List<Order> listOrders(Long userId, Integer status);
    Order getOrder(Long id);
    void cancelOrder(Long id, Long userId);
    void payOrder(Long id, Long userId);
    void deleteOrder(Long id, Long userId);
}

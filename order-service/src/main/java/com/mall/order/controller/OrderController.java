package com.mall.order.controller;

import com.mall.common.result.Result;
import com.mall.order.dto.CreateOrderRequest;
import com.mall.order.entity.Order;
import com.mall.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public Result<Order> createOrder(@RequestHeader("X-User-Id") Long userId,
                                      @RequestBody CreateOrderRequest request) {
        Order order = orderService.createOrder(userId, request.getAddress(),
                request.getOrderToken(), request.getItems());
        return Result.ok("下单成功", order);
    }

    @GetMapping("/list")
    public Result<List<Order>> listOrders(@RequestHeader("X-User-Id") Long userId,
                                           @RequestParam(required = false) Integer status) {
        return Result.ok(orderService.listOrders(userId, status));
    }

    @GetMapping("/{id}")
    public Result<Order> getOrder(@PathVariable Long id) {
        return Result.ok(orderService.getOrder(id));
    }

    @PutMapping("/{id}/cancel")
    public Result<Void> cancelOrder(@PathVariable Long id,
                                     @RequestHeader("X-User-Id") Long userId) {
        orderService.cancelOrder(id, userId);
        return Result.ok("订单已取消", null);
    }

    @PutMapping("/{id}/pay")
    public Result<Void> payOrder(@PathVariable Long id,
                                  @RequestHeader("X-User-Id") Long userId) {
        orderService.payOrder(id, userId);
        return Result.ok("支付成功", null);
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteOrder(@PathVariable Long id,
                                     @RequestHeader("X-User-Id") Long userId) {
        orderService.deleteOrder(id, userId);
        return Result.ok("订单已删除", null);
    }
}

package com.mall.payment.controller;

import com.mall.common.result.Result;
import com.mall.payment.entity.Payment;
import com.mall.payment.service.PaymentService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @Data
    public static class CreatePaymentRequest {
        @NotNull private Long orderId;
        @NotNull private Long userId;
        @NotNull private BigDecimal amount;
        private String payMethod;
    }

    @PostMapping
    public Result<Payment> createPayment(@RequestBody CreatePaymentRequest request) {
        Payment payment = paymentService.createPayment(
                request.getOrderId(), request.getUserId(),
                request.getAmount(), request.getPayMethod());
        return Result.ok("支付成功", payment);
    }
}

package com.mall.payment.service;

import com.mall.payment.entity.Payment;
import java.math.BigDecimal;

public interface PaymentService {
    Payment createPayment(Long orderId, Long userId, BigDecimal amount, String payMethod);
}

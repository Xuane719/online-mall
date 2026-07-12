package com.mall.order.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

@FeignClient(name = "payment-service")
public interface PaymentFeignClient {

    @PostMapping("/api/payment")
    Map<String, Object> createPayment(@RequestBody Map<String, Object> request);
}

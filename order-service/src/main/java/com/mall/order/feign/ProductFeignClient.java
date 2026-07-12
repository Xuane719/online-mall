package com.mall.order.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

@FeignClient(name = "product-service")
public interface ProductFeignClient {

    @GetMapping("/api/product/{id}")
    Map<String, Object> getProduct(@PathVariable Long id);

    @PutMapping("/api/product/{id}/stock/deduct")
    Map<String, Object> deductStock(@PathVariable Long id, @RequestBody Map<String, Integer> body);

    @PutMapping("/api/product/{id}/stock/rollback")
    Map<String, Object> rollbackStock(@PathVariable Long id, @RequestBody Map<String, Integer> body);
}

package com.mall.order.service;

import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.mall.common.exception.BusinessException;
import com.mall.common.result.ResultCode;
import com.mall.order.feign.ProductFeignClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * 对 product-service 的 Feign 调用统一包裹 Sentinel 资源，
 * 当调用超时或被 Sentinel 熔断/降级时，fallback 抛出 SERVICE_BUSY，
 * 由全局异常处理器返回 "商品服务繁忙，请稍后重试"。
 */
@Component
@RequiredArgsConstructor
public class ProductFallbackService {

    private final ProductFeignClient productFeignClient;

    @SentinelResource(value = "product-getProduct", fallback = "getProductFallback")
    public Map<String, Object> getProduct(Long id) {
        return productFeignClient.getProduct(id);
    }

    public Map<String, Object> getProductFallback(Long id, Throwable e) {
        throw new BusinessException(ResultCode.SERVICE_BUSY);
    }

    @SentinelResource(value = "product-deductStock", fallback = "deductStockFallback")
    public Map<String, Object> deductStock(Long id, Map<String, Integer> body) {
        return productFeignClient.deductStock(id, body);
    }

    public Map<String, Object> deductStockFallback(Long id, Map<String, Integer> body, Throwable e) {
        throw new BusinessException(ResultCode.SERVICE_BUSY);
    }

    @SentinelResource(value = "product-rollbackStock", fallback = "rollbackStockFallback")
    public Map<String, Object> rollbackStock(Long id, Map<String, Integer> body) {
        return productFeignClient.rollbackStock(id, body);
    }

    public Map<String, Object> rollbackStockFallback(Long id, Map<String, Integer> body, Throwable e) {
        throw new BusinessException(ResultCode.SERVICE_BUSY);
    }
}

package com.mall.gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayRouteConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                // 用户服务
                .route("user-service", r -> r
                        .path("/api/user/**")
                        .uri("lb://user-service"))
                // 商品服务
                .route("product-service", r -> r
                        .path("/api/product/**")
                        .uri("lb://product-service"))
                // 订单服务
                .route("order-service", r -> r
                        .path("/api/order/**")
                        .uri("lb://order-service"))
                // 支付服务
                .route("payment-service", r -> r
                        .path("/api/payment/**")
                        .uri("lb://payment-service"))
                .build();
    }
}

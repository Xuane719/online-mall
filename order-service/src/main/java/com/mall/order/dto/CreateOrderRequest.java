package com.mall.order.dto;

import lombok.Data;
import java.util.List;

@Data
public class CreateOrderRequest {
    private String address;
    private String orderToken;
    private List<OrderItemDTO> items;
}

package com.ordersphere.order_management.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderItemRequest {

    private Long productId;
    private String productName;
    private Integer productQuantity;
    private String productStatus;
}

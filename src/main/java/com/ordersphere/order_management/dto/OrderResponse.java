package com.ordersphere.order_management.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class OrderResponse {

    private Long orderId;
    private String status;
    private Integer totalPrice;
    private List<OrderItemResponse> orderedList;
}
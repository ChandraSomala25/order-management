package com.ordersphere.order_management.service;

import com.ordersphere.order_management.dto.OrderRequest;
import com.ordersphere.order_management.dto.OrderResponse;

public interface OrderService {

    OrderResponse createOrder(OrderRequest request) throws Exception;

    OrderResponse getOrder(Long id);
}

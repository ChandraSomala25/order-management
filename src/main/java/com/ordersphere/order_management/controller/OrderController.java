package com.ordersphere.order_management.controller;


import com.ordersphere.order_management.dto.OrderRequest;
import com.ordersphere.order_management.dto.OrderResponse;
import com.ordersphere.order_management.service.OrderService;
import com.ordersphere.order_management.util.RequestTracker;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;
    private final RequestTracker tracker;

    public OrderController(OrderService service, RequestTracker tracker) {
        this.service = service;
        this.tracker = tracker;
    }

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse createOrder(@RequestBody OrderRequest request) throws Exception {
        System.out.println(tracker.getRequestId());
        return service.createOrder(request);
    }

    @GetMapping("/{id}")
    public OrderResponse getOrder(@PathVariable Long id) {
        System.out.println(tracker.getRequestId());
        return service.getOrder(id);
    }
}

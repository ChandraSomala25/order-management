package com.ordersphere.order_management.service;

import com.ordersphere.order_management.dto.*;
import com.ordersphere.order_management.entity.Order;
import com.ordersphere.order_management.entity.OrderItem;
import com.ordersphere.order_management.exception.PrototypeBeanNotClosedException;
import com.ordersphere.order_management.exception.ResourceNotFoundException;
import com.ordersphere.order_management.repository.OrderRepository;
import com.ordersphere.order_management.util.OrderStatusManager;
import com.ordersphere.order_management.util.PriceCalculator;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService{

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderStatusManager statusManager;

    @Autowired
    private ObjectProvider<PriceCalculator> calculatorProvider;


    @Override
    public OrderResponse createOrder(OrderRequest request) throws PrototypeBeanNotClosedException {

//        int price;
//
//        try(PriceCalculator calculator = calculatorProvider.getObject()){
//            price = calculator.calculate(request.getQuantity());
//        }
//        catch(PrototypeBeanNotClosedException pe){
//            throw new PrototypeBeanNotClosedException("Prototype bean has to be closed");
//        }
        Order order = new Order();

        List<OrderItem> items = new ArrayList<>();
        int totalPrice = 0;

        for (OrderItemRequest itemRequest : request.getOrderedList()) {
            OrderItem item = new OrderItem();
            item.setProductId(itemRequest.getProductId());
            item.setProductName(itemRequest.getProductName());
            item.setQuantity(itemRequest.getProductQuantity());
            item.setProductStatus("CREATED");

            int itemPrice = 100 * itemRequest.getProductQuantity();
            item.setPrice(itemPrice);

            item.setOrder(order);
            items.add(item);

            totalPrice += itemPrice;
        }

        order.setOrderedList(items);
        order.setTotalPrice(totalPrice);
        order.setStatus("CREATED");

        Order savedOrder = orderRepository.save(order);

        return mapToResponse(savedOrder);
    }

    public OrderResponse getOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));

        return mapToResponse(order);
    }

    private OrderResponse mapToResponse(Order order) {
        OrderResponse response = new OrderResponse();
        response.setOrderId(order.getId());
        response.setStatus(order.getStatus());
        response.setTotalPrice(order.getTotalPrice());

        List<OrderItemResponse> itemResponses = new ArrayList<>();

        for (OrderItem item : order.getOrderedList()) {
            OrderItemResponse itemResponse = new OrderItemResponse();
            itemResponse.setProductId(item.getProductId());
            itemResponse.setProductName(item.getProductName());
            itemResponse.setQuantity(item.getQuantity());
            itemResponse.setProductStatus(item.getProductStatus());
            itemResponse.setPrice(item.getPrice());

            itemResponses.add(itemResponse);
        }

        response.setOrderedList(itemResponses);
        return response;
    }
}

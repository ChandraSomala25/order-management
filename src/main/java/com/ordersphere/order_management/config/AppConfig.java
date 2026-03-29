package com.ordersphere.order_management.config;

import com.ordersphere.order_management.util.OrderStatusManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public OrderStatusManager orderStatusManager(){
        return new OrderStatusManager();
    }
}

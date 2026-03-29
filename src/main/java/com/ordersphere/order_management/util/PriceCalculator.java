package com.ordersphere.order_management.util;

import com.ordersphere.order_management.exception.PrototypeBeanNotClosedException;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class PriceCalculator implements  AutoCloseable {

    public PriceCalculator(){
        System.out.println("Prototype bean created:  "+this);
    }

    public int calculate(int quantity){
        return  quantity*100;
    }

    @Override
    public void close() throws PrototypeBeanNotClosedException {
        System.out.println("Closing calculator");
    }
}

package com.ordersphere.order_management.util;

public class OrderStatusManager {

    public String getDefaultStatus() {
        return "CREATED";
    }

    public boolean isFinalStatus(String status) {
        return "DELIVERED".equals(status) || "CANCELLED".equals(status);
    }
}

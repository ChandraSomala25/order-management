package com.ordersphere.order_management.util;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

@Component
@Scope(
        value = WebApplicationContext.SCOPE_REQUEST,
        proxyMode = ScopedProxyMode.TARGET_CLASS
)

public class RequestTracker {

    public RequestTracker() {
        System.out.println("Request Bean Created: " + this);
    }

    public String getRequestId() {
        return "REQ-" + System.currentTimeMillis();
    }
}

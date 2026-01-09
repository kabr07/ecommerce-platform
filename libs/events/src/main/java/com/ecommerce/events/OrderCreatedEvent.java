package com.ecommerce.events;

public record OrderCreatedEvent(
        String orderId,
        String productId,
        int qty,
        String status,
        long createdAt // epoch millis
) {}

package com.ecommerce.events;

/**
 * Ивент изменения статуса заказа.
 */
public record OrderStatusChangedEvent(
        String orderId,
        String status,  // RESERVED / CANCELLED
        String reason,
        long changedAt  // epoch millis
) {}

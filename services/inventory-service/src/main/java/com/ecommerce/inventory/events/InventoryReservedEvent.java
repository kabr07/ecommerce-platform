package com.ecommerce.inventory.events;

public record InventoryReservedEvent(
        String orderId,
        String productId,
        int qty,
        String status,   // RESERVED | REJECTED
        String reason,
        String occurredAt
) {}

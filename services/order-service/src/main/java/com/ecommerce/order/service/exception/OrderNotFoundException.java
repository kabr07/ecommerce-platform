package com.ecommerce.order.service.exception;

/** Заказ не найден по orderId. */
public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(String orderId) {
        super("Order not found: " + orderId);
    }
}

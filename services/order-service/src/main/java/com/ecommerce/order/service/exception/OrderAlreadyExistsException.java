package com.ecommerce.order.service.exception;

/** Дубль заказа (orderId уже существует). */
public class OrderAlreadyExistsException extends RuntimeException {
    public OrderAlreadyExistsException(String orderId) {
        super("Order already exists: " + orderId);
    }
}

package com.ecommerce.order.service.exception;

/** Нехватка товара при резервировании. */
public class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(String message) {
        super(message);
    }
}

package com.ecommerce.order.api.dto;

/**
 * DTO ответа на создание заказа.
 * В MVP возвращаем статус и текст причины.
 */
public record CreateOrderResponse(
        String orderId,
        String status,
        String message
) {}

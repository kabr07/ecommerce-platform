package com.ecommerce.order.api.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

/**
 * DTO запроса на создание заказа.
 * В MVP: один товар в заказе.
 */
public record CreateOrderRequest(
        @NotBlank String orderId,
        @NotBlank String productId,
        @Min(1) int qty
) {}

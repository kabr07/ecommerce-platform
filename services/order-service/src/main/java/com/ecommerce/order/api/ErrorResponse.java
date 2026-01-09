package com.ecommerce.order.api;

import java.time.OffsetDateTime;

/** Единый формат ошибки для REST. */
public record ErrorResponse(
        OffsetDateTime timestamp,
        int status,
        String error,
        String message,
        String path
) {}

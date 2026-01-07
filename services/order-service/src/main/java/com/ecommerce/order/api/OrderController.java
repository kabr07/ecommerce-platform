package com.ecommerce.order.api;

import com.ecommerce.order.api.dto.CreateOrderRequest;
import com.ecommerce.order.api.dto.CreateOrderResponse;
import com.ecommerce.order.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST API заказов.
 * MVP: создаём заказ и сразу делаем reserve через gRPC.
 */
@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<CreateOrderResponse> create(@Valid @RequestBody CreateOrderRequest req) {
        OrderService.Result result = orderService.createOrder(req.orderId(), req.productId(), req.qty());

        return ResponseEntity.ok(new CreateOrderResponse(
                result.orderId(),
                result.status(),
                result.message()
        ));
    }
}

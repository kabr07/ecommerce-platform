package com.ecommerce.order.api;

import com.ecommerce.order.api.dto.CreateOrderRequest;
import com.ecommerce.order.api.dto.CreateOrderResponse;
import com.ecommerce.order.domain.OrderEntity;
import com.ecommerce.order.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public CreateOrderResponse create(@RequestBody CreateOrderRequest req) {
        OrderService.Result r = orderService.createOrder(req.orderId(), req.productId(), req.qty());
        return new CreateOrderResponse(r.orderId(), r.status(), r.message());
    }

    @GetMapping("/{orderId}")
    public CreateOrderResponse get(@PathVariable String orderId) {
        OrderEntity e = orderService.getOrder(orderId);
        // message = reason
        return new CreateOrderResponse(e.getOrderId(), e.getStatus(), e.getReason());
    }
}

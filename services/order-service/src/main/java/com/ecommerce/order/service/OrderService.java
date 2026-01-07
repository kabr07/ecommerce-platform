package com.ecommerce.order.service;

import com.ecommerce.order.grpc.InventoryGrpcClient;
import com.ecommerce.proto.inventory.v1.ReserveResponse;
import org.springframework.stereotype.Service;

/**
 * Сервис бизнес-логики заказов.
 * В MVP: только reserve через gRPC и возврат статуса.
 */
@Service
public class OrderService {

    private final InventoryGrpcClient inventoryGrpcClient;

    public OrderService(InventoryGrpcClient inventoryGrpcClient) {
        this.inventoryGrpcClient = inventoryGrpcClient;
    }

    public Result createOrder(String orderId, String productId, int qty) {
        // 1) Синхронно резервируем остаток в inventory-service
        ReserveResponse reserve = inventoryGrpcClient.reserve(orderId, productId, qty);

        // 2) В MVP статус заказа определяем от ответа inventory
        if (reserve.getReserved()) {
            return new Result(orderId, "RESERVED", reserve.getReason());
        }

        // На будущее: тут будет сага/компенсация
        return new Result(orderId, "CANCELLED", reserve.getReason());
    }

    /**
     * Внутренний результат сервиса (не DTO контроллера).
     */
    public record Result(String orderId, String status, String message) {}
}

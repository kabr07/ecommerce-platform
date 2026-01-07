package com.ecommerce.order.grpc;

import com.ecommerce.proto.inventory.v1.InventoryServiceGrpc;
import com.ecommerce.proto.inventory.v1.ReserveRequest;
import com.ecommerce.proto.inventory.v1.ReserveResponse;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;

/**
 * gRPC-клиент order-service -> inventory-service.
 * Здесь будет синхронный вызов Reserve (Unary RPC).
 */
@Service
public class InventoryGrpcClient {

    // Имя "inventory" должно совпадать с grpc.client.inventory в application.yml
    @GrpcClient("inventory")
    private InventoryServiceGrpc.InventoryServiceBlockingStub inventoryStub;

    public ReserveResponse reserve(String orderId, String productId, int qty) {
        ReserveRequest request = ReserveRequest.newBuilder()
                .setOrderId(orderId)
                .setProductId(productId)
                .setQuantity(qty)
                .build();

        // BlockingStub = синхронный вызов. Для MVP это нормально.
        return inventoryStub.reserve(request);
    }
}

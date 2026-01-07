package com.ecommerce.order.api;

import com.ecommerce.order.grpc.InventoryGrpcClient;
import com.ecommerce.proto.inventory.v1.ReserveResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GrpcTestController {

    private final InventoryGrpcClient inventoryGrpcClient;

    public GrpcTestController(InventoryGrpcClient inventoryGrpcClient) {
        this.inventoryGrpcClient = inventoryGrpcClient;
    }

    @GetMapping("/test/grpc/reserve")
    public String reserve(
            @RequestParam String orderId,
            @RequestParam String productId,
            @RequestParam int qty
    ) {
        ReserveResponse response = inventoryGrpcClient.reserve(orderId, productId, qty);
        return "reserved=" + response.getReserved() + ", reason=" + response.getReason();
    }
}

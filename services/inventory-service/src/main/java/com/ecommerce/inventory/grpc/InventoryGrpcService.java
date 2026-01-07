package com.ecommerce.inventory.grpc;

import com.ecommerce.proto.inventory.v1.InventoryServiceGrpc;
import com.ecommerce.proto.inventory.v1.ReserveRequest;
import com.ecommerce.proto.inventory.v1.ReserveResponse;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class InventoryGrpcService
        extends InventoryServiceGrpc.InventoryServiceImplBase {

    @Override
    public void reserve(
            ReserveRequest request,
            StreamObserver<ReserveResponse> responseObserver
    ) {
        ReserveResponse response = ReserveResponse.newBuilder()
                .setReserved(true)
                .setReason(
                        "Reserved productId=" + request.getProductId()
                        + " qty=" + request.getQuantity()
                        + " for orderId=" + request.getOrderId()
                )
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}

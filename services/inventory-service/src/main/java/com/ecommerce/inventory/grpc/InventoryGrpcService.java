package com.ecommerce.inventory.grpc;

import com.ecommerce.inventory.service.InventoryReserveService;
import com.ecommerce.proto.inventory.v1.InventoryServiceGrpc;
import com.ecommerce.proto.inventory.v1.ReserveRequest;
import com.ecommerce.proto.inventory.v1.ReserveResponse;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService // <-- ВОТ ЭТО КЛЮЧЕВО
public class InventoryGrpcService extends InventoryServiceGrpc.InventoryServiceImplBase {

    private final InventoryReserveService reserveService;

    public InventoryGrpcService(InventoryReserveService reserveService) {
        this.reserveService = reserveService;
    }

    @Override
    public void reserve(ReserveRequest request, StreamObserver<ReserveResponse> responseObserver) {
        ReserveResponse resp = reserveService.reserve(
                request.getOrderId(),
                request.getProductId(),
                request.getQuantity()
        );

        responseObserver.onNext(resp);
        responseObserver.onCompleted();
    }
}

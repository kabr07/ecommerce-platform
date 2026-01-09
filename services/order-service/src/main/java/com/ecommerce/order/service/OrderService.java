package com.ecommerce.order.service;

import com.ecommerce.events.OrderCreatedEvent;
import com.ecommerce.events.OrderStatusChangedEvent;
import com.ecommerce.order.domain.OrderEntity;
import com.ecommerce.order.events.AfterCommitPublisher;
import com.ecommerce.order.events.OrderEventProducer;
import com.ecommerce.order.grpc.InventoryGrpcClient;
import com.ecommerce.order.repo.OrderRepository;
import com.ecommerce.order.service.exception.InsufficientStockException;
import com.ecommerce.order.service.exception.OrderAlreadyExistsException;
import com.ecommerce.order.service.exception.OrderNotFoundException;
import com.ecommerce.proto.inventory.v1.ReserveResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class OrderService {

    private final InventoryGrpcClient inventoryGrpcClient;
    private final OrderRepository orderRepository;
    private final OrderEventProducer orderEventProducer;
    private final AfterCommitPublisher afterCommitPublisher;

    public OrderService(InventoryGrpcClient inventoryGrpcClient,
                        OrderRepository orderRepository,
                        OrderEventProducer orderEventProducer,
                        AfterCommitPublisher afterCommitPublisher) {
        this.inventoryGrpcClient = inventoryGrpcClient;
        this.orderRepository = orderRepository;
        this.orderEventProducer = orderEventProducer;
        this.afterCommitPublisher = afterCommitPublisher;
    }

    @Transactional(noRollbackFor = InsufficientStockException.class)
    public Result createOrder(String orderId, String productId, int qty) {
        if (qty <= 0) throw new IllegalArgumentException("qty must be > 0");

        if (orderRepository.existsByOrderId(orderId)) {
            throw new OrderAlreadyExistsException(orderId);
        }

        // 1) Сохраняем заказ в БД как NEW
        OrderEntity order = new OrderEntity(orderId, productId, qty, "NEW");
        orderRepository.save(order);

        // 2) Ивент "создан" — только ПОСЛЕ коммита (чтобы consumers могли найти заказ в БД)
        // 2) Ивент "создан" — только ПОСЛЕ коммита
        OrderCreatedEvent createdEvent = new OrderCreatedEvent(
                orderId, productId, qty, "NEW", System.currentTimeMillis()
        );
        afterCommitPublisher.run(() -> orderEventProducer.publishOrderCreated(createdEvent));


        // 3) Делаем reserve через gRPC
        ReserveResponse reserve = inventoryGrpcClient.reserve(orderId, productId, qty);

        if (reserve.getReserved()) {
            order.setStatus("RESERVED");
            order.setReason(reserve.getReason());
            orderRepository.save(order);

            // 4) Ивент изменения статуса ПОСЛЕ коммита
            OrderStatusChangedEvent statusEvent = new OrderStatusChangedEvent(
                    orderId, "RESERVED", reserve.getReason(), System.currentTimeMillis()
            );
            afterCommitPublisher.run(() -> orderEventProducer.publishOrderStatusChanged(statusEvent));

            return new Result(orderId, "RESERVED", reserve.getReason());
        }

        // 5) Не хватило стока — фиксируем CANCELLED в БД, но транзакцию не откатываем (noRollbackFor)
        order.setStatus("CANCELLED");
        order.setReason(reserve.getReason());
        orderRepository.save(order);

        OrderStatusChangedEvent statusEvent = new OrderStatusChangedEvent(
                orderId, "CANCELLED", reserve.getReason(), System.currentTimeMillis()
        );
        afterCommitPublisher.run(() -> orderEventProducer.publishOrderStatusChanged(statusEvent));


        // 6) Наружу отдаём 409
        throw new InsufficientStockException(reserve.getReason());
    }

    @Transactional(readOnly = true)
    public OrderEntity getOrder(String orderId) {
        return orderRepository.findByOrderId(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
    }

    public record Result(String orderId, String status, String message) {
    }
}

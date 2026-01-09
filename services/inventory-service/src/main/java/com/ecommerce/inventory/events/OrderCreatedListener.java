//package com.ecommerce.inventory.events;
//
//import com.ecommerce.events.OrderCreatedEvent;
//import com.ecommerce.inventory.service.InventoryReservationService;
//import org.springframework.kafka.annotation.KafkaListener;
//import org.springframework.stereotype.Component;
//
///**
// * Слушаем order.created и пытаемся зарезервировать остаток.
// * В MVP принимаем сообщение сразу как OrderCreatedEvent (без type headers),
// * поэтому тип задаётся через spring.json.value.default.type в application.yml.
// */
//@Component
//public class OrderCreatedListener {
//
//    private final InventoryReservationService reservationService;
//
//    public OrderCreatedListener(InventoryReservationService reservationService) {
//        this.reservationService = reservationService;
//    }
//
//    @KafkaListener(topics = "order.created", groupId = "inventory-service")
//    public void onOrderCreated(OrderCreatedEvent event) {
//        // qty / orderId / productId — под твой общий event
//        reservationService.reserve(event.orderId(), event.productId(), event.qty());
//    }
//}

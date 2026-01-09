package com.ecommerce.inventory.events;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class InventoryEventProducer {

    public static final String TOPIC_INVENTORY_RESERVED = "inventory.reserved";

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public InventoryEventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishReservationResult(InventoryReservedEvent event) {
        kafkaTemplate.send(TOPIC_INVENTORY_RESERVED, event.orderId(), event);
    }
}

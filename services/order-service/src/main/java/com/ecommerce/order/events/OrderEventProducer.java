package com.ecommerce.order.events;

import com.ecommerce.events.OrderCreatedEvent;
import com.ecommerce.events.OrderStatusChangedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

/**
 * Паблишим события заказа в Kafka.
 * Ключ = orderId, чтобы все события одного заказа попадали в одну партицию.
 */
@Component
public class OrderEventProducer {

    public static final String TOPIC_ORDER_CREATED = "order.created";
    public static final String TOPIC_ORDER_STATUS_CHANGED = "order.status-changed";

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public OrderEventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishOrderCreated(OrderCreatedEvent event) {
        kafkaTemplate.send(TOPIC_ORDER_CREATED, event.orderId(), event);
    }

    public void publishOrderStatusChanged(OrderStatusChangedEvent event) {
        kafkaTemplate.send(TOPIC_ORDER_STATUS_CHANGED, event.orderId(), event);
    }
}

package com.orders.kafkaproducer.service;

import com.orders.kafkaproducer.model.OrderEvent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String topicName;

    public OrderEventProducer(KafkaTemplate<String, Object> kafkaTemplate,
                              @Value("${kafka.topic.order-events}") String topicName) {
        this.kafkaTemplate = kafkaTemplate;
        this.topicName = topicName;
    }

    public void send(OrderEvent event) {
        kafkaTemplate.send(topicName, event.getOrderId(), event);
    }
}


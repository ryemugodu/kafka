package com.orders.kafkaproducer.controller;

import com.orders.kafkaproducer.model.OrderEvent;
import com.orders.kafkaproducer.service.OrderEventProducer;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderEventProducer orderEventProducer;

    public OrderController(OrderEventProducer orderEventProducer) {
        this.orderEventProducer = orderEventProducer;
    }

    @PostMapping
    public ResponseEntity<Void> createOrder(@RequestBody OrderEvent orderEvent) {
        orderEventProducer.send(orderEvent);
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }
}


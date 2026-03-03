package com.orders.kafkaproducer.model;

public class OrderEvent {

    private String orderId;
    private String status;
    private String description;

    public OrderEvent() {
    }

    public OrderEvent(String orderId, String status, String description) {
        this.orderId = orderId;
        this.status = status;
        this.description = description;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}


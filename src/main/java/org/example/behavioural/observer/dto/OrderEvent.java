package org.example.behavioural.observer.dto;

import java.time.Instant;

public class OrderEvent {
    private final String orderId;
    private final OrderStatus previousStatus;
    private final OrderStatus newStatus;
    private Instant timestamp;

    public OrderEvent(String orderId, OrderStatus previousStatus, OrderStatus newStatus) {
        this.orderId = orderId;
        this.previousStatus = previousStatus;
        this.newStatus = newStatus;
        this.timestamp = Instant.now();
    }

    public String getOrderId() { return orderId; }
    public OrderStatus getPreviousStatus() { return previousStatus; }
    public OrderStatus getNewStatus() { return newStatus; }
    public Instant getTimestamp() { return timestamp; }
}

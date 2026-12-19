package org.example.behavioural.observer.subject;

import org.example.behavioural.observer.listener.OrderEventListener;
import org.example.behavioural.observer.dto.OrderEvent;
import org.example.behavioural.observer.dto.OrderStatus;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final String orderId;
    private OrderStatus status;
    private final List<OrderEventListener> listeners = new ArrayList<>();

    public Order(String orderId) {
        this.orderId = orderId;
        this.status = OrderStatus.CREATED;
    }

    public void addListener(OrderEventListener listener) {
        this.listeners.add(listener);
    }

    public void removeListener(OrderEventListener listener) {
        this.listeners.remove(listener);
    }

    public void updateStatus(OrderStatus newStatus) {
        OrderStatus previousStatus = this.status;
        this.status = newStatus;
        OrderEvent event = new OrderEvent(orderId, previousStatus, newStatus);
        notifyListener(event);
    }

    private void notifyListener(OrderEvent event) {
        for(OrderEventListener listener: listeners) {
            listener.onOrderStatusChanged(event);
        }
    }
}

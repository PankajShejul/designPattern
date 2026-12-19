package org.example.behavioural.observer.listener;

import org.example.behavioural.observer.dto.OrderEvent;

public interface OrderEventListener {
    void onOrderStatusChanged(OrderEvent orderEvent);
}

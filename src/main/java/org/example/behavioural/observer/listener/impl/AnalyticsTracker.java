package org.example.behavioural.observer.listener.impl;

import org.example.behavioural.observer.dto.OrderEvent;
import org.example.behavioural.observer.listener.OrderEventListener;

import java.util.Map;

public class AnalyticsTracker implements OrderEventListener {
    private final AnalyticsClient analyticsClient;

    public AnalyticsTracker(AnalyticsClient client) {
        this.analyticsClient = client;
    }


    @Override
    public void onOrderStatusChanged(OrderEvent event) {
        analyticsClient.track("order_status_change", Map.of(
                "order_id", event.getOrderId(),
                "from_status", event.getPreviousStatus().name(),
                "to_status", event.getNewStatus().name(),
                "timestamp", event.getTimestamp().toString()
        ));
    }
}

class AnalyticsClient {
    void track(String eventName, Map<String, String> metadata) {

    }
}
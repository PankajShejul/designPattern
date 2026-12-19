package org.example.behavioural.strategy;

import org.example.behavioural.strategy.dto.RideRequest;
import org.example.structural.adapter.Money;

public interface PricingStrategy {
    Money calculateFare(RideRequest request);
    String getStrategyName();
}

package org.example.behavioural.strategy;

import org.example.behavioural.strategy.dto.RideRequest;
import org.example.structural.adapter.Money;

public class PricingEngine {
    private final PricingStrategyResolver pricingStrategyResolver;
    public PricingEngine(PricingStrategyResolver resolver) {
        this.pricingStrategyResolver = resolver;
    }

    public Money calculateFare(RideRequest request) {
        PricingStrategy strategy = pricingStrategyResolver.resolve(request.getType());
        Money fare = strategy.calculateFare(request);
        return fare;
    }
}

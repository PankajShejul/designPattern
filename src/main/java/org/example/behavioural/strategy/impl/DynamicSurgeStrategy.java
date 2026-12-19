package org.example.behavioural.strategy.impl;

import org.example.behavioural.strategy.PricingStrategy;
import org.example.behavioural.strategy.dto.DemandTracker;
import org.example.behavioural.strategy.dto.RideRequest;
import org.example.structural.adapter.Money;

public class DynamicSurgeStrategy implements PricingStrategy {
    public final PricingStrategy baseStrategy;
    public final DemandTracker demandTracker;

    public DynamicSurgeStrategy(PricingStrategy pricingStrategy, DemandTracker demandTracker) {
        this.baseStrategy = pricingStrategy;
        this.demandTracker = demandTracker;
    }

    @Override
    public Money calculateFare(RideRequest request) {
        Money baseFare = baseStrategy.calculateFare(request);
        double surgeMultiplier = demandTracker.getSurgeMultiplier(request.getPickupZone());
        return baseFare.multiplyBy(surgeMultiplier);
    }

    @Override
    public String getStrategyName() {
        return "DYNAMIC_SURGE";
    }
}

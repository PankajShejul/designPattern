package org.example.behavioural.strategy.impl;

import org.example.behavioural.strategy.PricingStrategy;
import org.example.behavioural.strategy.dto.RideRequest;
import org.example.structural.adapter.Money;

public class FlatRateStrategy implements PricingStrategy {
    private final Money baseFare;
    private final Money perKilometerRate;

    public FlatRateStrategy(Money baseFare, Money perKilometerRate) {
        this.baseFare = baseFare;
        this.perKilometerRate = perKilometerRate;
    }

    @Override
    public Money calculateFare(RideRequest request) {
        double distance = request.getDistanceKm();
        return baseFare.add(perKilometerRate.multiplyBy(distance));
    }

    @Override
    public String getStrategyName() {
        return "FLAT_RATE";
    }
}



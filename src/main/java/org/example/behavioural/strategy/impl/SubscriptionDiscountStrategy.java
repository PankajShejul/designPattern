package org.example.behavioural.strategy.impl;

import org.example.behavioural.strategy.PricingStrategy;
import org.example.behavioural.strategy.dto.RideRequest;
import org.example.structural.adapter.Money;

public class SubscriptionDiscountStrategy implements PricingStrategy {
    private final PricingStrategy baseStrategy;
    private final double discountPercentage;

    public SubscriptionDiscountStrategy(PricingStrategy baseStrategy, double discountPercentage) {
        this.baseStrategy = baseStrategy;
        this.discountPercentage = discountPercentage;
    }


    @Override
    public Money calculateFare(RideRequest request) {
        Money baseFare = baseStrategy.calculateFare(request);
        return baseFare.multiplyBy(1.0-discountPercentage);
    }

    @Override
    public String getStrategyName() {
        return "SUBSCRIPTION_DISCOUNT";
    }
}

package org.example.behavioural.strategy;

import java.util.Map;

public class PricingStrategyResolver {
    private final Map<String, PricingStrategy> strategies;

    public PricingStrategyResolver(Map<String, PricingStrategy> strategies) {
        this.strategies = strategies;
    }

    public PricingStrategy resolve(String type) {
        return strategies.getOrDefault(type, strategies.get("FLAT_RATE"));
    }
}

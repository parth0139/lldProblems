package com.fininfra.contexts.intf;

import com.fininfra.contexts.impl.Ticket;

import java.util.Map;

public abstract class PricingStrategy {
    protected final Map<VehicleType, Double> pricingMap;

    protected PricingStrategy() {
        pricingMap = Map.of(
                VehicleType.TWO_WHEELER, 10.0,
                VehicleType.FOUR_WHEELER, 15.0,
                VehicleType.HEAVY_VEHICLE, 25.0
        );
    }

    protected double getPrice(VehicleType type) {
        return pricingMap.getOrDefault(type, 0.0);
    }
    public abstract double calculatePrice(Ticket ticket);
}

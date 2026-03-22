package org.uber.uber.strategy;

public class AutoPricingStrategy implements VehiclePricingStrategy {
    @Override
    public double getBaseFare() {
        return 20.0;
    }

    @Override
    public double getPerKmRate() {
        return 12.0;
    }
}

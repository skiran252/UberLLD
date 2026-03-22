package org.uber.uber.strategy;

public class CabPricingStrategy implements VehiclePricingStrategy {
    @Override
    public double getBaseFare() {
        return 50.0;
    }

    @Override
    public double getPerKmRate() {
        return 20.0;
    }
}

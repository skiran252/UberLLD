package org.uber.uber.strategy;

public class BikePricingStrategy implements VehiclePricingStrategy {
    @Override
    public double getBaseFare() {
        return 10.0;
    }

    @Override
    public double getPerKmRate() {
        return 5.0;
    }
}

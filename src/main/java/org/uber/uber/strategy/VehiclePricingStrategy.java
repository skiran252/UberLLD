package org.uber.uber.strategy;

public interface VehiclePricingStrategy {
    double getBaseFare();
    double getPerKmRate();
}

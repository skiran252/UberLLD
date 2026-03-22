package org.uber.uber.strategy;

import org.uber.uber.model.Location;

public interface PricingStrategy {
    double calculateFare(Location pickup, Location drop, VehiclePricingStrategy vehiclePricing);
}

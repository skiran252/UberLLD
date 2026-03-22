package org.uber.uber.strategy;

import org.springframework.stereotype.Component;
import org.uber.uber.model.Location;

@Component
public class SurgePricingStrategy implements PricingStrategy{
    private static final double SURGE_MULTIPLIER = 2.0;

    @Override
    public double calculateFare(Location pickup, Location drop, VehiclePricingStrategy vehiclePricing) {
        double distance = distance(pickup.getLatitude(), pickup.getLongitude(), drop.getLatitude(), drop.getLongitude());
        return (vehiclePricing.getBaseFare() + (distance * vehiclePricing.getPerKmRate())) * SURGE_MULTIPLIER;
    }

    private double distance(double lat1, double lon1, double lat2, double lon2){
        double dx = lat2 - lat1;
        double dy = lon2 - lon1;
        return Math.sqrt(dx * dx + dy * dy);
    }
}

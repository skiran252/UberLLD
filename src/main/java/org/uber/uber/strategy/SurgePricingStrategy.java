package org.uber.uber.strategy;

import org.springframework.stereotype.Component;
import org.uber.uber.model.Location;

@Component
public class SurgePricingStrategy implements PricingStrategy{
    private static final double RATE_PER_KM = 20.0;
    private static final double BASE_RATE = 100.0;

    @Override
    public double calculateFare(Location pickup, Location drop) {
        double distance = distance(pickup.getLatitude(), pickup.getLongitude(), drop.getLatitude(), drop.getLongitude());
        return BASE_RATE + (distance * RATE_PER_KM);
    }

    private double distance(double lat1, double lon1, double lat2, double lon2){
        double dx = lat2 - lat1;
        double dy = lon2 - lon1;
        return Math.sqrt(dx * dx + dy * dy);
    }
}

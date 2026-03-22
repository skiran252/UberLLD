package org.uber.uber.factory;

import org.springframework.stereotype.Component;
import org.uber.uber.enums.VehicleType;
import org.uber.uber.strategy.AutoPricingStrategy;
import org.uber.uber.strategy.BikePricingStrategy;
import org.uber.uber.strategy.CabPricingStrategy;
import org.uber.uber.strategy.VehiclePricingStrategy;

@Component
public class VehiclePricingFactory {

    public VehiclePricingStrategy getPricingStrategy(VehicleType vehicleType) {
        if (vehicleType == null) {
            // Default to cab pricing if not specified
            return new CabPricingStrategy();
        }

        switch (vehicleType) {
            case BIKE:
                return new BikePricingStrategy();
            case AUTO:
                return new AutoPricingStrategy();
            case CAB_MINI:
            case CAB_SEDAN:
            case CAB_SUV:
            default:
                return new CabPricingStrategy();
        }
    }
}

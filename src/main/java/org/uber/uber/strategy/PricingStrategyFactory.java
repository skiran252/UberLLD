package org.uber.uber.strategy;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.uber.uber.model.Location;

import java.time.LocalTime;

@Component
@RequiredArgsConstructor
public class PricingStrategyFactory {

    private final BasePricingStrategy basePricingStrategy;
    private final SurgePricingStrategy surgePricingStrategy;

    public PricingStrategy getPricingStrategy(Location pickup, Location drop) {
        // Simple logic for interview: Surge pricing between 5 PM and 8 PM
        LocalTime now = LocalTime.now();
        if (now.isAfter(LocalTime.of(17, 0)) && now.isBefore(LocalTime.of(20, 0))) {
            return surgePricingStrategy;
        }
        return basePricingStrategy;
    }
}

package org.uber.uber.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.uber.uber.enums.DriverStatus;
import org.uber.uber.enums.VehicleType;
import org.uber.uber.model.Driver;
import org.uber.uber.model.Location;
import org.uber.uber.repository.DriverRepository;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DriverService {
    private final DriverRepository driverRepository;

    public Driver register(Driver driver) {
        driver.setStatus(DriverStatus.AVAILABLE);
        return driverRepository.save(driver);
    }

    public Driver getById(Long id) {
        return driverRepository.findById(id).orElseThrow(() -> new RuntimeException("Driver not found" + id));
    }

    public List<Driver> getAll() {
        return driverRepository.findAll();
    }

    public Driver findNearestDriver(Location pickup, VehicleType requestedVehicleType) {
        List<Driver> available = driverRepository.findByStatusAndVehicle_VehicleType(DriverStatus.AVAILABLE, requestedVehicleType);

        return available.stream().min(Comparator.comparingDouble(d -> distance(d.getCurrentLocation(), pickup)))
                .orElse(null);
    }
    private double distance(Location a, Location b) {
        double dx = a.getLatitude() - b.getLatitude();
        double dy = a.getLongitude() - b.getLongitude();
        return Math.sqrt(dx * dx + dy * dy);
    }


}

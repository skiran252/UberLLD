package org.uber.uber.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.uber.uber.dto.RideRequestDto;
import org.uber.uber.exception.DriverNotAvailableException;
import org.uber.uber.exception.InvalidRideStateException;
import org.uber.uber.exception.RiderNotFoundException;
import org.uber.uber.model.*;
import org.uber.uber.enums.DriverStatus;
import org.uber.uber.enums.RideStatus;
import org.uber.uber.repository.DriverRepository;
import org.uber.uber.repository.RideRepository;
import org.uber.uber.strategy.PricingStrategy;
import org.uber.uber.strategy.PricingStrategyFactory;
import org.uber.uber.strategy.VehiclePricingStrategy;
import org.uber.uber.factory.VehiclePricingFactory;

@Service
@RequiredArgsConstructor
public class RideService {
    private final RideRepository rideRepository;
    private final DriverRepository driverRepository;
    private final RiderService riderService;
    private final DriverService driverService;
    private final PaymentService paymentService;
    private final PricingStrategyFactory pricingStrategyFactory;
    private final VehiclePricingFactory vehiclePricingFactory;

    @Transactional
    public Ride requestRide(RideRequestDto dto) {
        Rider rider = riderService.getById(dto.getRiderId());
        if (rider == null) {
            throw new RiderNotFoundException("Rider not found: " + dto.getRiderId());
        }

        Location pickup = new Location(dto.getPickupLat(), dto.getPickupLon());
        Location drop = new Location(dto.getDropLat(), dto.getDropLon());

        Driver driver = driverService.findNearestDriver(pickup, dto.getRequestedVehicleType());
        if (driver == null) {
            throw new DriverNotAvailableException("No drivers available");
        }

        PricingStrategy pricingStrategy = pricingStrategyFactory.getPricingStrategy(pickup, drop);
        VehiclePricingStrategy vehiclePricing = vehiclePricingFactory.getPricingStrategy(dto.getRequestedVehicleType());
        double fare = pricingStrategy.calculateFare(pickup, drop, vehiclePricing);

        Ride ride = new Ride();
        ride.setRider(rider);
        ride.setDriver(driver);
        ride.setPickup(pickup);
        ride.setDrop(drop);
        ride.setFare(fare);
        ride.setStatus(RideStatus.PAYMENT_PENDING);

        driver.setStatus(DriverStatus.ON_RIDE);
        driverRepository.save(driver);

        return rideRepository.save(ride);
    }

    @Transactional
    public Ride payAndConfirm(Long rideId, double amount) {
        Ride ride = getById(rideId);
        if (ride.getStatus() != RideStatus.PAYMENT_PENDING) {
            throw new InvalidRideStateException(
                    "Ride is not in PAYMENT_PENDING state. Current: " + ride.getStatus()
            );
        }
        paymentService.makePayment(ride, amount);

        ride.setStatus(RideStatus.CONFIRMED);
        return rideRepository.save(ride);
    }

    @Transactional
    public Ride startRide(Long rideId) {
        Ride ride = getById(rideId);
        if (ride.getStatus() != RideStatus.CONFIRMED) {
            throw new InvalidRideStateException(
                    "Can only start a CONFIRMED ride. Current: " + ride.getStatus()
            );
        }
        ride.setStatus(RideStatus.IN_PROGRESS);
        return rideRepository.save(ride);
    }

    @Transactional
    public Ride completeRide(Long rideId) {
        Ride ride = getById(rideId);
        if (ride.getStatus() != RideStatus.IN_PROGRESS) {
            throw new InvalidRideStateException(
                    "Can only complete an IN_PROGRESS ride. Current: " + ride.getStatus()
            );
        }
        ride.setStatus(RideStatus.COMPLETED);
        ride.getDriver().setStatus(DriverStatus.AVAILABLE);
        driverRepository.save(ride.getDriver());
        return rideRepository.save(ride);
    }

    @Transactional
    public Ride cancelRide(Long rideId) {
        Ride ride = getById(rideId);
        if (ride.getStatus() == RideStatus.IN_PROGRESS || ride.getStatus() == RideStatus.COMPLETED) {
            throw new InvalidRideStateException(
                    "Cannot cancel ride in state: " + ride.getStatus()
            );
        }
        ride.setStatus(RideStatus.CANCELLED);
        ride.getDriver().setStatus(DriverStatus.AVAILABLE);
        driverRepository.save(ride.getDriver());
        return rideRepository.save(ride);
    }

    public Ride getById(Long id) {
        return rideRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ride not found: " + id));
    }
}

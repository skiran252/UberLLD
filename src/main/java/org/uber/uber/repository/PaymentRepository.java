package org.uber.uber.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.uber.uber.model.Payment;
import org.uber.uber.model.Ride;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Optional<Payment> findByRide(Ride ride);
}

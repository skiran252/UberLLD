package org.uber.uber.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.uber.uber.model.Ride;

public interface RideRepository extends JpaRepository<Ride, Long> {
}

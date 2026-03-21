package org.uber.uber.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.uber.uber.enums.DriverStatus;
import org.uber.uber.model.Driver;

import java.util.List;

public interface DriverRepository extends JpaRepository<Driver, Long> {
    List<Driver> findByStatus(DriverStatus status);
}

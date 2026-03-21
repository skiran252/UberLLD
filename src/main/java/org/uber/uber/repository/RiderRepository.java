package org.uber.uber.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.uber.uber.model.Rider;

public interface RiderRepository extends JpaRepository<Rider, Long> {
}

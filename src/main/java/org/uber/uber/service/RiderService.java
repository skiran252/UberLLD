package org.uber.uber.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.uber.uber.model.Ride;
import org.uber.uber.model.Rider;
import org.uber.uber.repository.RiderRepository;

import java.util.List;


@Service
@RequiredArgsConstructor
public class RiderService {
    private final RiderRepository riderRepoistory;

    private Rider register(Rider rider) {
        return riderRepoistory.save(rider);
    }

    private Rider getById(Long id) {
        return riderRepoistory.findById(id).orElseThrow( () -> new RuntimeException("Rider not found" + id));
    }

    private List<Rider> getAll() {
        return riderRepoistory.findAll();
    }
}

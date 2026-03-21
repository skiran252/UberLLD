package org.uber.uber.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.uber.uber.model.Ride;
import org.uber.uber.model.Rider;
import org.uber.uber.service.RiderService;

import java.util.List;

@RestController
@RequestMapping("/api/riders")
@RequiredArgsConstructor
public class RiderController {
    private final RiderService riderService;

    @PostMapping
    public ResponseEntity<Rider> register(@RequestBody Rider rider) {
        return ResponseEntity.ok(riderService.register(rider));
    }

    @GetMapping
    public ResponseEntity<List<Rider>> getALl() {
        return ResponseEntity.ok(riderService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Rider> getById(@PathVariable Long id) {
        return ResponseEntity.ok(riderService.getById(id));
    }
}

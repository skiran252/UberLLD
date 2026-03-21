package org.uber.uber.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.uber.uber.dto.PaymentRequestDTO;
import org.uber.uber.dto.RideRequestDto;
import org.uber.uber.model.Ride;
import org.uber.uber.service.RideService;

@RestController
@RequestMapping("/api/rides")
@RequiredArgsConstructor
public class RideController {
    private final RideService rideService;

    @PostMapping("/request")
    public ResponseEntity<Ride> requestRide(@RequestBody RideRequestDto dto) {
        return ResponseEntity.ok(rideService.requestRide(dto));
    }

    @PostMapping("/{id}/pay")
    public ResponseEntity<Ride> pay(
            @PathVariable Long id,
            @RequestBody PaymentRequestDTO dto) {
        return ResponseEntity.ok(rideService.payAndConfirm(id, dto.getAmount()));
    }

    @PostMapping("/{id}/start")
    public ResponseEntity<Ride> start(@PathVariable Long id) {
        return ResponseEntity.ok(rideService.startRide(id));
    }

    @PostMapping("/{id}/complete")
    public ResponseEntity<Ride> complete(@PathVariable Long id) {
        return ResponseEntity.ok(rideService.completeRide(id));
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<Ride> cancel(@PathVariable Long id) {
        return ResponseEntity.ok(rideService.cancelRide(id));
    }
}

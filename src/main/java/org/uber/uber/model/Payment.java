package org.uber.uber.model;

import jakarta.persistence.*;
import org.uber.uber.enums.PaymentStatus;

public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name="ride_id")
    private Ride ride;

    private double amount;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status = PaymentStatus.PENDING;
}

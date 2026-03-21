package org.uber.uber.dto;

import lombok.Data;

@Data
public class PaymentRequestDTO {
    private Long rideId;
    private double amount;
}

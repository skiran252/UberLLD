package org.uber.uber.dto;

import lombok.Data;

@Data
public class RideRequestDto {
    private Long riderId;
    private double pickupLat;
    private double pickupLon;
    private double dropLat;
    private double dropLon;

}

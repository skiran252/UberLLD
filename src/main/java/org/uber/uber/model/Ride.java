package org.uber.uber.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.uber.uber.enums.RideStatus;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Ride {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "rider_id")
    private Rider rider;

    @ManyToOne
    @JoinColumn(name = "driver_id")
    private Driver driver;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name="latitude", column = @Column(name="pickup_lat")),
            @AttributeOverride(name="longiture", column = @Column(name="pickup_lng"))
    })
    private Location pickup;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name="latitude", column = @Column(name="drop_lat")),
            @AttributeOverride(name="longiture", column = @Column(name="drop_lng"))
    })
    private Location drop;

    @Enumerated(EnumType.STRING)
    private RideStatus status = RideStatus.REQUESTED;

    private double fare;
}

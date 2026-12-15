package com.parking.api.model;

import jakarta.persistence.*;
import lombok.Data;


import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Data
@Entity
@Table(name = "parking_session")
public class ParkingSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY , optional = false)
    @JoinColumn(name = "vehicle_id" , nullable = false)
    private Vehicle vehicle;

    @ManyToOne(fetch = FetchType.LAZY , optional = false)
    @JoinColumn(name = "parking_spot_id" , nullable = false)
    private ParkingSpot parkingSpot;

    @Column(name = "entry_time", nullable = false ,updatable = false)
    private OffsetDateTime entryTime;

    @Column
    private OffsetDateTime exitTime;

    @Column
    private OffsetDateTime exitAuthorizedAt;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal baseRate;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal additionalHourRate;

}

package com.parking.api.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "parking_spots")
public class ParkingSpot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING)
    @Column(name = "vehicle_type", length = 20, nullable = false)//-checkDB
    private VehicleType vehicleType;

    @Column(name = "location", length = 100 , nullable = false)
    private String location;

    @Enumerated(EnumType.STRING)
    @Column(name = "spot_status"  , length = 20, nullable = false)//-checkDB
    private SpotStatus status;
}

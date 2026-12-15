package com.parking.api.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Table(name = "vehicles")
@Entity
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "plate" , length = 7 , nullable = false, unique = true)
    private String plate;

    @Enumerated(EnumType.STRING)
    @Column(name = "vehicle_type" , length = 20 ,nullable = false)//-checkDB
    private VehicleType vehicleType;

    @Column(name = "owner_name" , length = 150, nullable = false)
    private String ownerName;
}

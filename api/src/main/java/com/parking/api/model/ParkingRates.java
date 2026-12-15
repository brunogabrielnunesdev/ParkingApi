package com.parking.api.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Table(name = "parking_rates")
@Data
public class ParkingRates {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING)
    @Column(name = "vehicle_type", length = 20, nullable = false, unique = true)//checkDB
    private VehicleType vehicleType;

    @Column(name = "base_rate", nullable = false , precision = 10 , scale = 2)//checkDB
    private BigDecimal baseRate;

    @Column(name = "additionalHourRate" , nullable = false , precision = 10 , scale = 2)//checkDB
    private BigDecimal additionalHourRate;

}

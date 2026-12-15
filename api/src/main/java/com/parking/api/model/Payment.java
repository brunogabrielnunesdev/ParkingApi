package com.parking.api.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Data
@Table(name = "payment")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne
    @JoinColumn(
            name = "parking_session_id",
            nullable = false,
            unique = true,
            updatable = false
    )
    private ParkingSession parkingSession;

    @Column(name = "amount" , nullable = false , precision = 10, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_method" , length = 20)
    private PaymentMethod paymentMethod;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status" , length = 20 , nullable = false)
    private PaymentStatus status;

    @Column(nullable = false ,updatable = false)
    private OffsetDateTime createdAt;

    @Column
    private OffsetDateTime paidAt;

    @Column
    private OffsetDateTime dueAt;

    @Column(name = "authorized_by" , length = 150 , updatable = false)
    private String authorizedBy;



}

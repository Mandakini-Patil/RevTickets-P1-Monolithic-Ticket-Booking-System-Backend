package com.revtickets.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;

    private Double amount;

    private String method;

    private String status;

    @OneToOne
    @JoinColumn(name = "booking_id")
    private Booking booking;
}

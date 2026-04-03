package com.copyright.payment.entity;

import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.Entity;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "payments")
@Getter
@Setter
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private UUID registrationId;
    private String status;          // pending, completed, failed
    private String paymentGateway;  // stripe, razorpay

    private LocalDateTime createdAt;

    // getters/setters
}

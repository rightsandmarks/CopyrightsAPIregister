package com.copyright.payment.entity;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.Entity;
import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity
@Table(name = "payment_webhooks")
@Getter
@Setter
public class PaymentWebhook {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long paymentId;
    private String payload;     // raw JSON payload
    private LocalDateTime receivedAt;

    // getters/setters
}
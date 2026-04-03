package com.copyright.pricing.entity;

import com.copyright.registration.entity.Registration;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "pricing")
@Getter
@Setter
public class Pricing {

    @Id
    @GeneratedValue
    private UUID id;
    private Double basePrice;
    private Double tax;
    private Double serviceFee;
    private Double totalPrice;

    // getters/setters
    @OneToOne
    @JoinColumn(name = "registration_id", referencedColumnName = "id")
    private Registration registration;
}

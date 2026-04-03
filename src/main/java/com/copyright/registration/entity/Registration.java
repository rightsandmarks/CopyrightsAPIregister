package com.copyright.registration.entity;

import com.copyright.pricing.entity.Pricing;
import com.copyright.work.entity.Work;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "registrations")
@Getter
@Setter
public class Registration {

    @Id
    @GeneratedValue
    private UUID id;

    private String accountNumber;

    @ManyToOne
    @JoinColumn(name = "contact_id")
    private Person contact;

    @ManyToOne
    @JoinColumn(name = "billing_id")
    private Person billing;

    private boolean acceptedTerms;

    private String status = "DRAFT";

    @CreationTimestamp
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "registration", cascade = CascadeType.ALL)
    private List<Work> works;

    @OneToOne(mappedBy = "registration", cascade = CascadeType.ALL)
    private Pricing pricing;


}

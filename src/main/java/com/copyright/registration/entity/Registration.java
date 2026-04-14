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

    @Column(name = "account_number", length = 255)
    private String accountNumber;

    @ManyToOne
    @JoinColumn(name = "contact_id")
    private Person contact;

    @ManyToOne
    @JoinColumn(name = "billing_id")
    private Person billing;

    @Column(name = "accepted_terms", nullable = false)
    private boolean acceptedTerms;

    @Column(name = "status", nullable = false, length = 20)
    private String status = "DRAFT";

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "registration", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Work> works;

    @OneToOne(mappedBy = "registration", cascade = CascadeType.ALL, orphanRemoval = true)
    private Pricing pricing;

    // ✅ Proper getter
    public String getStatus() {
        return status;
    }

    // Helper methods to manage works
    public void addWork(Work work) {
        works.add(work);
        work.setRegistration(this);
    }

    public void removeWork(Work work) {
        works.remove(work);
        work.setRegistration(null);
    }
}
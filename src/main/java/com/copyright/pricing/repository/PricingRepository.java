package com.copyright.pricing.repository;

import com.copyright.pricing.entity.Pricing;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PricingRepository extends JpaRepository<Pricing, UUID> {
    Optional<Pricing> findByRegistrationId(UUID registrationId);
}

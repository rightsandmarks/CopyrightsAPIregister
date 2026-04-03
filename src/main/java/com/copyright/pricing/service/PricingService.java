package com.copyright.pricing.service;

import com.copyright.pricing.entity.Pricing;
import com.copyright.pricing.repository.PricingRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class PricingService {

    private final PricingRepository pricingRepository;

    public PricingService(PricingRepository pricingRepository) {
        this.pricingRepository = pricingRepository;
    }

    public Pricing calculatePricing(UUID registrationId, int workCount, int fileCount) {
        // Example: base price = 100 per work + 20 per file
        double basePrice = (workCount * 100.0) + (fileCount * 20.0);
        double tax = basePrice * 0.18; // 18% GST example
        double serviceFee = 50.0;      // flat service fee
        double totalPrice = basePrice + tax + serviceFee;

        Pricing pricing = pricingRepository.findByRegistrationId(registrationId)
                .orElse(new Pricing());

        //pricing.setRegistrationId(registrationId);
        pricing.setBasePrice(basePrice);
        pricing.setTax(tax);
        pricing.setServiceFee(serviceFee);
        pricing.setTotalPrice(totalPrice);

        return pricingRepository.save(pricing);
    }
}

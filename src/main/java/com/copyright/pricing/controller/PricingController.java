package com.copyright.pricing.controller;

import com.copyright.pricing.entity.Pricing;
import com.copyright.pricing.service.PricingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/registrations/{registrationId}/pricing")
public class PricingController {

    private final PricingService pricingService;

    public PricingController(PricingService pricingService) {
        this.pricingService = pricingService;
    }

    @GetMapping
    public ResponseEntity<Pricing> getPricing(@PathVariable UUID registrationId,
                                              @RequestParam int workCount,
                                              @RequestParam int fileCount) {
        Pricing pricing = pricingService.calculatePricing(registrationId, workCount, fileCount);
        return ResponseEntity.ok(pricing);
    }
}

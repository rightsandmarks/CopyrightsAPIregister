package com.copyright.payment.controller;

import com.copyright.payment.entity.Payment;
import com.copyright.payment.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public ResponseEntity<Payment> createPayment(
            @RequestParam UUID registrationId,
            @RequestParam String gateway) {

        Payment payment = paymentService.createPayment(registrationId, gateway);
        return ResponseEntity.ok(payment);
    }
}
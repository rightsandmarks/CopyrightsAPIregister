package com.copyright.payment.controller;

import com.copyright.payment.service.PaymentWebhookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments/webhook")
public class PaymentWebhookController {

    private final PaymentWebhookService webhookService;

    public PaymentWebhookController(PaymentWebhookService webhookService) {
        this.webhookService = webhookService;
    }

    @PostMapping
    public ResponseEntity<String> receiveWebhook(
            @RequestParam Long paymentId,
            @RequestParam String status,
            @RequestBody String payload) {

        webhookService.handleWebhook(paymentId, payload, status);
        return ResponseEntity.ok("Webhook processed successfully");
    }
}

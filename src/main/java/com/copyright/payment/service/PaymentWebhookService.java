package com.copyright.payment.service;

import com.copyright.payment.entity.Payment;
import com.copyright.payment.entity.PaymentWebhook;
import com.copyright.payment.repository.PaymentRepository;
import com.copyright.payment.repository.PaymentWebhookRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PaymentWebhookService {

    private final PaymentRepository paymentRepository;
    private final PaymentWebhookRepository webhookRepository;

    public PaymentWebhookService(PaymentRepository paymentRepository,
                                 PaymentWebhookRepository webhookRepository) {
        this.paymentRepository = paymentRepository;
        this.webhookRepository = webhookRepository;
    }

    public void handleWebhook(Long paymentId, String payload, String status) {
        // Save webhook payload
        PaymentWebhook webhook = new PaymentWebhook();
        webhook.setPaymentId(paymentId);
        webhook.setPayload(payload);
        webhook.setReceivedAt(LocalDateTime.now());
        webhookRepository.save(webhook);

        // Update payment status
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
        payment.setStatus(status); // "success" or "failed"
        paymentRepository.save(payment);
    }
}
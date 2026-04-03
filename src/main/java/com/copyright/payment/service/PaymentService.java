package com.copyright.payment.service;

import com.copyright.payment.entity.Payment;
import com.copyright.payment.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public Payment createPayment(UUID registrationId, String gateway) {
        Payment payment = new Payment();
        payment.setRegistrationId(registrationId);
        payment.setStatus("pending");
        payment.setPaymentGateway(gateway);
        payment.setCreatedAt(LocalDateTime.now());

        return paymentRepository.save(payment);
    }
}

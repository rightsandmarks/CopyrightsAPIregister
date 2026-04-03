package com.copyright.payment.repository;

import com.copyright.payment.entity.PaymentWebhook;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentWebhookRepository extends JpaRepository<PaymentWebhook, Long> {}


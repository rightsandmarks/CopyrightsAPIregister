package com.copyright.payment.repository;

import com.copyright.payment.entity.Payment;
import com.copyright.registration.entity.PaymentOld;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {}
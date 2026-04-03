package com.copyright.Notification.service;

import com.copyright.Notification.entity.Notification;
import com.copyright.Notification.repository.NotificationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final EmailService emailService;

    public NotificationService(NotificationRepository notificationRepository, EmailService emailService) {
        this.notificationRepository = notificationRepository;
        this.emailService = emailService;
    }

    public Notification sendNotification(Long registrationId, String email, String loginUrl) {
        // Generate temporary password
        String tempPassword = UUID.randomUUID().toString().substring(0, 8);

        // Send email
        emailService.sendCredentialsEmail(email, loginUrl, tempPassword);

        // Save notification record
        Notification notification = new Notification();
        notification.setRegistrationId(registrationId);
        notification.setEmail(email);
        notification.setLoginUrl(loginUrl);
        notification.setTemporaryPassword(tempPassword);
        notification.setSentAt(LocalDateTime.now());

        return notificationRepository.save(notification);
    }
}
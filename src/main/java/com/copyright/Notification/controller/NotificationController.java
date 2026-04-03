package com.copyright.Notification.controller;

import com.copyright.Notification.entity.Notification;
import com.copyright.Notification.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/email")
    public ResponseEntity<Notification> sendEmailNotification(
            @RequestParam Long registrationId,
            @RequestParam String email,
            @RequestParam String loginUrl) {

        Notification notification = notificationService.sendNotification(registrationId, email, loginUrl);
        return ResponseEntity.ok(notification);
    }
}
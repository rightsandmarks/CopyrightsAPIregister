package com.copyright.Notification.service;


import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendCredentialsEmail(String to, String loginUrl, String tempPassword) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Your Login Credentials");
        message.setText("Welcome!\n\nLogin URL: " + loginUrl +
                "\nEmail: " + to +
                "\nTemporary Password: " + tempPassword +
                "\n\nPlease change your password after login.");
        mailSender.send(message);
    }
}
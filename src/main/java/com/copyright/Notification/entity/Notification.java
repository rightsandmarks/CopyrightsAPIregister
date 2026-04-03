package com.copyright.Notification.entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;


@Entity
@Table(name = "notifications")
@Getter
@Setter
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long registrationId;
    private String email;
    private String loginUrl;
    private String temporaryPassword;
    private LocalDateTime sentAt;

    // getters/setters
}
package com.copyright.registration.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "persons")
@Getter
@Setter
public class Person {

    @Id
    @GeneratedValue
    private UUID id;

    private String title;
    private String firstName;
    private String lastName;
    private String companyName;
    private String country;
    private String telephone;
    private String email;

    @CreationTimestamp
    private LocalDateTime createdAt;
}

package com.copyright.registration.repository;

import com.copyright.registration.entity.Registration;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RegistrationRepository extends JpaRepository<Registration, UUID> {


}

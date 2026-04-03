package com.copyright.registration.service;

import com.copyright.registration.Dto.RegistrationDto;
import com.copyright.registration.Dto.RegistrationResponseDto;
import com.copyright.registration.entity.Registration;
import com.copyright.registration.entity.RegistrationRequest;

import java.util.UUID;


public interface RegistrationService {

    RegistrationResponseDto create(RegistrationRequest request);

    Registration confirmRegistration(UUID registrationId);

    Registration finalizeRegistration(UUID registrationId);
}

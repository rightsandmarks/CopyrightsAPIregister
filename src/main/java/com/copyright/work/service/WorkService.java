package com.copyright.work.service;


import com.copyright.registration.entity.RegistrationRequest;
import com.copyright.work.Dto.WorkDto;
import com.copyright.work.Dto.WorkResponseDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.UUID;


public interface WorkService {


    WorkResponseDto createWork(UUID registrationId, WorkDto request);
}

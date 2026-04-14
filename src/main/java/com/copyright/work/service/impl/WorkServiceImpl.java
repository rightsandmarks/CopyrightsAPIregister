package com.copyright.work.service.impl;

import com.copyright.registration.entity.Registration;
import com.copyright.registration.entity.User;
import com.copyright.registration.repository.RegistrationRepository;
import com.copyright.registration.repository.UserRepository;
import com.copyright.work.Dto.WorkDto;
import com.copyright.work.Dto.WorkResponseDto;
import com.copyright.work.entity.DurationEnum;
import com.copyright.work.entity.Work;
import com.copyright.work.repository.WorkRepository;
import com.copyright.work.service.WorkService;
import org.hibernate.annotations.CurrentTimestamp;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@Transactional
public class WorkServiceImpl implements WorkService {

    private final RegistrationRepository registrationRepository;
    private final WorkRepository workRepository;
    private final UserRepository userRepository;

    public WorkServiceImpl(RegistrationRepository registrationRepository,
                           WorkRepository workRepository, UserRepository userRepository) {
        this.registrationRepository = registrationRepository;
        this.workRepository = workRepository;
        this.userRepository = userRepository;
    }

    @Override
    public WorkResponseDto createWork(UUID registrationId, WorkDto request) {

        Registration reg = registrationRepository.findById(registrationId)
                .orElseThrow(() -> new RuntimeException("Registration not found"));

       /* User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        work.setUser(user);*/


        if (!"DRAFT".equals(reg.getStatus())) {
            throw new RuntimeException("Registration must be in DRAFT status");
        }

        Work work = new Work();
        work.setRegistration(reg);
        work.setCopyrightOwner((String) request.getCopyrightOwner());
        work.setTitleOfWork((String) request.getTitleOfWork());
        work.setAdditionalInformation((String) request.getAdditionalInformation());
        work.setDurationYears(DurationEnum.valueOf((String)request.getDurationYears())); // must match enum
        work.setStatus("DRAFT");
        work.setCreatedAt(LocalDateTime.now());
        work.setUpdatedAt(LocalDateTime.now());

        Work saved = workRepository.save(work);

        WorkResponseDto response = new WorkResponseDto();
        response.setWorkId(saved.getWorkId());
       // response.setRegistrationId(reg.getUserId().toString());
        response.setRegistrationId(String.valueOf(registrationId));
        response.setStatus((String) saved.getStatus());
        response.setCreatedAt((LocalDateTime) saved.getCreatedAt());

        return response;
    }
}
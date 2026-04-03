package com.copyright.registration.controller;

import com.copyright.registration.Dto.RegistrationDto;
import com.copyright.registration.Dto.RegistrationResponseDto;
import com.copyright.registration.entity.Registration;
import com.copyright.registration.entity.RegistrationRequest;
import com.copyright.registration.service.RegistrationService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/copyright")
@AllArgsConstructor
public class RegistrationController {

    private RegistrationService registrationService;




    @PostMapping(value = "/registration", produces = "application/json", consumes = "application/json")
    public ResponseEntity<RegistrationResponseDto> create(@Valid @RequestBody RegistrationRequest request) {

        RegistrationResponseDto response = registrationService.create(request);
        System.out.println("response..."+response);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @PostMapping("/{registrationId}/confirm")
    public ResponseEntity<Registration> confirmRegistration(@PathVariable UUID registrationId) {
        Registration confirmed = registrationService.confirmRegistration(registrationId);
        return ResponseEntity.ok(confirmed);
    }

    @PostMapping("/{registrationId}/finalize")
    public ResponseEntity<Registration> finalizeRegistration(@PathVariable UUID registrationId) {
        Registration finalized = registrationService.finalizeRegistration(registrationId);
        return ResponseEntity.ok(finalized);
    }


}

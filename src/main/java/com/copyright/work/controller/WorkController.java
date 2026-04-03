package com.copyright.work.controller;

import com.copyright.work.Dto.WorkDto;
import com.copyright.work.Dto.WorkResponseDto;

import com.copyright.work.service.WorkService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;


@RestController
@RequestMapping("/copyright/registration")
public class WorkController {

    private final WorkService workService;

    public WorkController(WorkService workService) {
        this.workService = workService;
    }

    @PostMapping("/{registrationId}/works")
    public ResponseEntity<WorkResponseDto> addWork(
            @PathVariable UUID registrationId,
            @Valid @RequestBody WorkDto request) {
        System.out.println("controller registrationId : "+registrationId);
        WorkResponseDto response = workService.createWork(registrationId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
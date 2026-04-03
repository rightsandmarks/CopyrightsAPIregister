package com.copyright.registration.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class RegistrationResponseDto {

    private UUID registrationId;
    private String status;
    private String message;


}

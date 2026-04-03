package com.copyright.registration.Dto;

import com.copyright.work.Dto.WorkDto;
import lombok.Data;

@Data
public class RegistrationDto {

    private UserDto user;
    private WorkDto work;
}

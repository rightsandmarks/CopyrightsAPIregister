package com.copyright.registration.Dto;

import com.copyright.work.Dto.WorkDto;
import lombok.Data;

@Data
public class RegistrationDto {

    private UserDto user;
    private WorkDto work;

    // ✅ Explicit getter (optional, Lombok already generates this)
    public WorkDto getWork() {
        return work;
    }


}

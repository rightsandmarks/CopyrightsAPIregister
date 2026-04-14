package com.copyright.work.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class WorkResponseDto {
    private UUID workId;
    private String registrationId;
    private String status;
    private LocalDateTime createdAt;


    // ✅ If you want explicit setters, they must assign values properly:
    public void setRegistrationId(String registrationId) {
        this.registrationId = registrationId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setWorkId(UUID workId) {this.workId = workId;    }
}

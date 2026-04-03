package com.copyright.work.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class WorkResponseDto {
    private String workId;
    private String registrationId;
    private String status;
    private LocalDateTime createdAt;


}

package com.copyright.registration.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {

    private String name;
    private String email;
    private String phoneNumber;
    private String billAddress;
    private String contAddress;
    private String nationality;
    private String dateOfBirth;
    private String identificationDocument;
    private String role;
    private String registrationDate;

}

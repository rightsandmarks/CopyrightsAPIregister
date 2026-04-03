package com.copyright.registration.entity;

import com.copyright.registration.Dto.AddressDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ContactDetails {

    @NotBlank
    private String title;

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    private String companyName;

    @NotBlank
    @Size(min = 2, max = 2)
    private String country;

    @NotBlank
    private String telephone;

    @Email
    @NotBlank
    private String email;

    @Valid
    @NotNull
    private AddressDto address;
}
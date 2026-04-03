package com.copyright.registration.entity;

import com.copyright.registration.Dto.AddressDto;
import jakarta.validation.Valid;
import lombok.Data;
import lombok.Getter;

@Data
@Getter
public class BillingDetails {

    private boolean sameAsContact = false;

    private String title;
    private String firstName;
    private String lastName;
    private String companyName;
    private String country;
    private String telephone;
    private String email;

    @Valid
    private AddressDto address;
}
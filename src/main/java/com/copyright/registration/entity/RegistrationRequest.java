package com.copyright.registration.entity;

import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Setter
@Getter
public class RegistrationRequest {

    private String accountNumber;

    @Valid
    @NotNull
    private ContactDetails contactDetails;     // dto package
    @Valid
    private BillingDetails billingDetails;     // dto package


    @AssertTrue(message = "Terms must be accepted")
    private boolean acceptedTerms;
}

package com.copyright.registration.impl;

import com.copyright.registration.entity.*;
import com.copyright.registration.repository.AddressRepository;
import com.copyright.registration.repository.PersonRepository;
import com.copyright.registration.repository.RegistrationRepository;
import com.copyright.registration.Dto.AddressDto;
import com.copyright.registration.Dto.RegistrationResponseDto;
import com.copyright.registration.exception.ValidationException;
import com.copyright.registration.service.RegistrationService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;


@Service
@Transactional
@AllArgsConstructor

public class RegistrationServiceImpl implements RegistrationService {

    private final PersonRepository personRepository;
    private final AddressRepository addressRepository;
    private final RegistrationRepository registrationRepository;



    // =========================================================
    // NEW CREATE METHOD
    // =========================================================

    @Override
    public RegistrationResponseDto create(RegistrationRequest request) {

      if (!request.isAcceptedTerms()) {
            throw new ValidationException("Terms must be accepted");
        }

        // 1. Save Contact
        Person contact = mapToPerson(request.getContactDetails());
        contact = personRepository.save(contact);
        saveAddress(request.getContactDetails().getAddress(), contact);

        // 2. Save Billing
        Person billing;
        if (request.getBillingDetails() != null) {
            if (request.getBillingDetails().isSameAsContact()) {
                billing = contact;
            } else {
                billing = mapToPerson(request.getBillingDetails());
                billing = personRepository.save(billing);
                saveAddress(request.getBillingDetails().getAddress(), billing);
            }
        } else {
            billing = contact;
        }

        // 3. Save Registration
        Registration registration = new Registration();
        registration.setAccountNumber(request.getAccountNumber());
        registration.setContact(contact);
        registration.setBilling(billing);
        registration.setAcceptedTerms(true);
        registration.setStatus("DRAFT");

        registration = registrationRepository.save(registration);

        // 4. Build Response
        RegistrationResponseDto response = new RegistrationResponseDto();


        response.setRegistrationId(registration.getId()); // ensure String
        response.setStatus(registration.getStatus());
        response.setMessage("Registration created successfully");

        return response;
    }

    public Registration confirmRegistration(UUID registrationId) {

        Registration registration = registrationRepository.findById(registrationId)
                .orElseThrow(() -> new RuntimeException("Registration not found"));

        // Check preconditions: works, files, pricing must exist
        if (registration.getWorks() == null || registration.getWorks().isEmpty()) {
            throw new RuntimeException("No works found for this registration");
        }

        boolean hasFiles = registration.getWorks().stream()
                .anyMatch(work -> work.getFiles() != null && !work.getFiles().isEmpty());

        if (!hasFiles) {
            throw new RuntimeException("No files uploaded for works");
        }

        if (registration.getPricing() == null) {
            throw new RuntimeException("Pricing not calculated yet");
        }

        // Update status
        registration.setStatus("confirmed");
        return registrationRepository.save(registration);
    }

    @Override
    public Registration finalizeRegistration(UUID registrationId) {
      Registration registration = registrationRepository.findById(registrationId)
                .orElseThrow(() -> new RuntimeException("Registration not found"));

        if (!"confirmed".equals(registration.getStatus())) {
            throw new RuntimeException("Registration must be confirmed before finalization");
        }

        registration.setStatus("completed");
        return registrationRepository.save(registration);
    }


    // =========================================================
    // MAPPING METHODS
    // =========================================================
    private Person mapToPerson(@Valid @NotNull ContactDetails contactDetails) {

        Person person = new Person();
        person.setTitle(contactDetails.getTitle());
        person.setFirstName(contactDetails.getFirstName());
        person.setLastName(contactDetails.getLastName());
        person.setCompanyName(contactDetails.getCompanyName());
        person.setCountry(contactDetails.getCountry());
        person.setTelephone(contactDetails.getTelephone());
        person.setEmail(contactDetails.getEmail());

        return person;
    }
    private Person mapToPerson(@Valid BillingDetails billingDetails) {

        Person person = new Person();
        person.setTitle(billingDetails.getTitle());
        person.setFirstName(billingDetails.getFirstName());
        person.setLastName(billingDetails.getLastName());
        person.setCompanyName(billingDetails.getCompanyName());
        person.setCountry(billingDetails.getCountry());
        person.setTelephone(billingDetails.getTelephone());
        person.setEmail(billingDetails.getEmail());

        return person;
    }

    private void saveAddress(AddressDto addressDto, Person person) {

        Address address = new Address();
        address.setPerson(person);
        address.setLine1(addressDto.getLine1());
        address.setLine2(addressDto.getLine2());
        address.setLine3(addressDto.getLine3());
        address.setCity(addressDto.getCity());
        address.setState(addressDto.getState());
        address.setPostalCode(addressDto.getPostalCode());
        address.setCountry(person.getCountry());

        addressRepository.save(address);
    }


}
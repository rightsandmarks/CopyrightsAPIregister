package com.copyright.registration.Dto;


import lombok.Data;

@Data
public class AddressDto {

    private String line1;
    private String line2;
    private String line3;
    private String city;
    private String state;
    private String postalCode;
}
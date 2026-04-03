package com.copyright.certificate.Dto;

import lombok.Data;

@Data
public class CertificationDto {

    private String application;
    private String issuedDate;
    private String expirationDate;
    private String certificationType;
    private String certificationFile;
    private String status;
}

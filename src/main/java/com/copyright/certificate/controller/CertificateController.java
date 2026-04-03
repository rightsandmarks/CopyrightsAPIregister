package com.copyright.certificate.controller;

import com.copyright.certificate.entity.Certificate;
import com.copyright.certificate.service.CertificateService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/works")
public class CertificateController {

    private final CertificateService certificateService;

    public CertificateController(CertificateService certificateService) {
        this.certificateService = certificateService;
    }

    @PostMapping("/{workId}/certificate")
    public ResponseEntity<Certificate> generateCertificate(@PathVariable Long workId) {
        Certificate certificate = certificateService.generateCertificate(workId);
        return ResponseEntity.ok(certificate);
    }
}
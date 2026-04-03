package com.copyright.certificate.service;

import com.copyright.certificate.entity.Certificate;
import com.copyright.certificate.repository.CertificateRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class CertificateService {

    private final CertificateRepository certificateRepository;

    public CertificateService(CertificateRepository certificateRepository) {
        this.certificateRepository = certificateRepository;
    }

    public Certificate generateCertificate(Long workId) {
        // Simulate PDF generation and upload
        String certificateUrl = "https://storage.example.com/certificates/"
                + UUID.randomUUID() + ".pdf";

        Certificate certificate = new Certificate();
        certificate.setWorkId(workId);
        certificate.setCertificateUrl(certificateUrl);
        certificate.setIssuedAt(LocalDateTime.now());

        return certificateRepository.save(certificate);
    }
}

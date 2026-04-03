package com.copyright.certificate.Dto;

import lombok.Builder;
import lombok.Data;
import java.time.Instant;

@Data
@Builder
public class CertificateData {
    private String certificateId;
    private String workTitle;
    private String ownerName;
    private String referenceId;
    private String fileHash;
    private Instant depositTimestamp;
    private String blockchainTx;
}


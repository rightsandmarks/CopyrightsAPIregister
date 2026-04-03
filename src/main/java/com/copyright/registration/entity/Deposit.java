package com.copyright.registration.entity;

import lombok.Data;
import java.time.Instant;

@Data
public class Deposit {
    private String id;
    private String title;
    private String status;
    private String fileHash;
    private Instant uploadedAt;
    private String blockchainTx;
}

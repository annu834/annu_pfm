package com.pfm.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
public class Consent {

    @Id
    private String consentId;

    private UUID userId;

    private String status; // PENDING, ACTIVE, REVOKED

    private LocalDateTime expiry;

    public void setCreatedAt(LocalDateTime now) {
    }
}


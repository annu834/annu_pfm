package com.pfm.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Entity
    @Table(name = "consents")
    @Data
    public class ConsentInitiate {

        @Id
        @GeneratedValue
        private UUID id;

        private String userId; // Keycloak subject (sub)

        private String status; // INITIATED, ACTIVE, REVOKED

        private String purpose;

        private LocalDate fromDate;
        private LocalDate toDate;

        private Instant createdAt;
    }



package com.pfm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class ConsentInitiateResponseDto {

    private UUID consentId;
    private String status;
}


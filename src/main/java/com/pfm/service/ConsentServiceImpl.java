package com.pfm.service;

import com.pfm.aa.AaConsentClient;
import com.pfm.dto.ConsentRequestDto;
import com.pfm.entity.Consent;
import com.pfm.repository.ConsentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ConsentServiceImpl {

    private final ConsentRepository consentRepo;
    private final AaConsentClient aaClient;

    public String initiateConsent(ConsentRequestDto dto) {

        String consentId = aaClient.createConsent(dto);

        Consent consent = new Consent();
        consent.setConsentId(consentId);
        consent.setUserId(dto.getUserId());
        consent.setStatus("PENDING");
        consent.setCreatedAt(LocalDateTime.now());

        consentRepo.save(consent);
        return consentId;
    }
}


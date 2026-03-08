package com.pfm.service;

import com.pfm.aa.AaConsentInitiateClient;
import com.pfm.dto.ConsentInitiateRequestDto;
import com.pfm.entity.ConsentInitiate;
import com.pfm.repository.ConsentIntiateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ConsentInitiateService {

    private final ConsentIntiateRepository consentIntiateRepository;
    private final AaConsentInitiateClient aaConsentInitiateClient;

    public ConsentInitiate initiateConsent(
            ConsentInitiateRequestDto request,
            JwtAuthenticationToken token) {

        // 1. Get authenticated user
       // String userId = token.getToken().getSubject();

        // 2. Save consent locally
        ConsentInitiate consent = new ConsentInitiate();
        //consent.setUserId(userId);
        consent.setPurpose(request.getPurpose());
        consent.setFromDate(request.getFromDate());
        consent.setToDate(request.getToDate());
        consent.setStatus("INITIATED");
        consent.setCreatedAt(Instant.now());

        consent = consentIntiateRepository.save(consent);

        // 3. Prepare AA request
        Map<String, Object> aaRequest = buildAaConsentRequest(consent, request);

        // 4. Call Account Aggregator
        aaConsentInitiateClient.initiateConsent(aaRequest);

        return consent;
    }

    private Map<String, Object> buildAaConsentRequest(
            ConsentInitiate consent,
            ConsentInitiateRequestDto request) {

        Map<String, Object> map = new HashMap<>();

        map.put("consentId", consent.getId().toString());
        map.put("purpose", request.getPurpose());
        map.put("fiTypes", request.getFiTypes());

        map.put("dataRange", Map.of(
                "from", request.getFromDate().toString(),
                "to", request.getToDate().toString()
        ));

        map.put("timestamp", Instant.now().toString());

        return map;
    }
}

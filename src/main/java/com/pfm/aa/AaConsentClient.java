package com.pfm.aa;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class AaConsentClient {

    private final RestTemplate restTemplate;

    public String createConsent(Object payload) {

        // Real AA sandbox URL goes here
        return restTemplate.postForObject(
                "https://aa-sandbox/Consent",
                payload,
                String.class
        );
    }
}


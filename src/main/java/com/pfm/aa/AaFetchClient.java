package com.pfm.aa;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class AaFetchClient {

    private final RestTemplate restTemplate;

    public String fetchEncryptedFi(String consentId) {

        return restTemplate.getForObject(
                "https://aa-sandbox/FI/fetch/" + consentId,
                String.class
        );
    }
}


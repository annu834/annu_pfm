package com.pfm.aa;

import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpEntity;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.net.http.HttpHeaders;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class AaConsentInitiateClient {

    private final RestTemplate restTemplate;

    //@Value("${aa.base-url}")
    private String aaBaseUrl;

//    public void initiateConsent(
////            Map<String, Object> aaRequest) {
////
//////        HttpHeaders headers = new HttpHeaders();
//////        headers.setContentType(MediaType.APPLICATION_JSON);
//////
//////        HttpEntity<Map<String, Object>> entity =
//////                new HttpEntity<>(aaRequest, headers);
////
////        @Nullable Object payload;
////        return restTemplate.postForObject(
////                "https://aa-sandbox/Consent",
////                Object,
////                String.class
////        );
public String initiateConsent(Object payload) {

    // Real AA sandbox URL goes here
    return restTemplate.postForObject(
            "https://aa-sandbox/Consent",
            payload,
            String.class
    );
    }
}

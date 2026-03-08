package com.pfm.controller;

import com.pfm.dto.ConsentInitiateRequestDto;
import com.pfm.dto.ConsentInitiateResponseDto;
import com.pfm.entity.Consent;
import com.pfm.entity.ConsentInitiate;
import com.pfm.service.ConsentInitiateService;
import com.pfm.service.JwtAuthenticationToken;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/aa/consent")
@RequiredArgsConstructor
public class ConsentInitiateController {

    private final ConsentInitiateService consentInitiateService;

    @PostMapping("/initiates")
   // @PreAuthorize("hasRole('USER')")
    public ResponseEntity<ConsentInitiateResponseDto> initiateConsent(
            @RequestBody ConsentInitiateRequestDto request,
            JwtAuthenticationToken token) {

        ConsentInitiate consent =
                consentInitiateService.initiateConsent(request, token);

        return ResponseEntity.ok(
                new ConsentInitiateResponseDto(
                        consent.getId(),
                        consent.getStatus()
                )
        );
    }
}


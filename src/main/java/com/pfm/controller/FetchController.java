package com.pfm.controller;

import com.pfm.service.FetchServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/aa/fetch")
@RequiredArgsConstructor
public class FetchController {

    private final FetchServiceImpl fetchService;

    @PostMapping("/{consentId}")
    public ResponseEntity<Void> fetch(@PathVariable String consentId) {

        fetchService.fetchAndStore(consentId);
        return ResponseEntity.ok().build();
    }
}


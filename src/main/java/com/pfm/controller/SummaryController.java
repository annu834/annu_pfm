package com.pfm.controller;

import com.pfm.dto.MonthlySummaryDto;
import com.pfm.service.SummaryServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/summary")
@RequiredArgsConstructor
public class SummaryController {

    private final SummaryServiceImpl summaryService;

    @GetMapping
    public MonthlySummaryDto summary() {
        return summaryService.summary();
    }
}


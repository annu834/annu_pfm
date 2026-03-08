package com.pfm.dto;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class ConsentInitiateRequestDto {

    private List<String> fiTypes;
    private LocalDate fromDate;
    private LocalDate toDate;
    private String purpose;
}


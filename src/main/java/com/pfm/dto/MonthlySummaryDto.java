package com.pfm.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class MonthlySummaryDto {
    private double totalIncome;
    private double totalExpense;
    private double balance;
}


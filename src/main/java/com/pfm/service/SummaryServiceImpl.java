package com.pfm.service;

import com.pfm.dto.MonthlySummaryDto;
import com.pfm.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SummaryServiceImpl {

    private final TransactionRepository txnRepo;

    public MonthlySummaryDto summary() {

        double income = txnRepo.sumByType("CREDIT");
        double expense = txnRepo.sumByType("DEBIT");

        return new MonthlySummaryDto(
                income,
                expense,
                income - expense
        );
    }
}


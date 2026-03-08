package com.pfm.mapper;

import com.pfm.entity.Transaction;

import java.time.LocalDate;
import java.util.List;

public final class TransactionMapper {

    private TransactionMapper() {}

    public static List<Transaction> fromFiJson(String json) {

        // Parse AA FI JSON
        // Normalize to internal model

        Transaction txn = new Transaction();
        txn.setAmount(1500.00);
        txn.setNarration("SWIGGY");
        txn.setType("DEBIT");
        txn.setTxnDate(LocalDate.now());

        return List.of(txn);
    }
}


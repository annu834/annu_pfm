package com.pfm.service;

import com.pfm.entity.Transaction;
import com.pfm.aa.AaFetchClient;
import com.pfm.aa.crypto.CryptoService;
import com.pfm.entity.Consent;
import com.pfm.mapper.TransactionMapper;
import com.pfm.repository.ConsentRepository;
import com.pfm.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FetchServiceImpl {

    private final ConsentRepository consentRepo;
    private final AaFetchClient fetchClient;
    private final CryptoService cryptoService;
    private final TransactionRepository txnRepo;

    public void fetchAndStore(String consentId) {

        Consent consent = consentRepo
                .findByConsentIdAndStatus(consentId, "ACTIVE")
                .orElseThrow(() ->
                        new IllegalStateException("Consent not active"));

        String encryptedFi = fetchClient.fetchEncryptedFi(consentId);
        String decryptedJson = cryptoService.decrypt(encryptedFi);

        List<Transaction> transactions =
                TransactionMapper.fromFiJson(decryptedJson);

        txnRepo.saveAll(transactions);
    }
}


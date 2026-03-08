package com.pfm.aa.crypto;

import org.springframework.stereotype.Component;

@Component
public class CryptoService {

    public String decrypt(String encryptedPayload) {

        /*
         REAL WORLD:
         - Load FIU private key
         - Decrypt JWE (RSA + AES)
         */

        // Sandbox simplification
        return encryptedPayload;
    }
}


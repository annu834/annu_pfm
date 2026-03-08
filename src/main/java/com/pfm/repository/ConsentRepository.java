package com.pfm.repository;

import com.pfm.entity.Consent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ConsentRepository
        extends JpaRepository<Consent, String> {

    Optional<Consent> findByConsentIdAndStatus(
            String consentId, String status);
}

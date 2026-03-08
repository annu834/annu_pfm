package com.pfm.repository;

import com.pfm.entity.ConsentInitiate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ConsentIntiateRepository
            extends JpaRepository<ConsentInitiate, UUID> {
    }



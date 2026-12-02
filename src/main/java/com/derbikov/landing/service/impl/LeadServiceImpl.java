package com.derbikov.landing.service.impl;

import com.derbikov.landing.dto.LeadRequest;
import com.derbikov.landing.dto.LeadResponse;
import com.derbikov.landing.model.Lead;
import com.derbikov.landing.service.LeadService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
class LeadServiceImpl implements LeadService {

    private static final Logger log = LoggerFactory.getLogger(LeadServiceImpl.class);

    private final LeadRepository repository;

    LeadServiceImpl(LeadRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public LeadResponse create(LeadRequest request) {
        if (request.website() != null && !request.website().isBlank()) {
            // Bot filled the hidden field: answer like a normal success so it doesn't retry.
            log.info("Dropped honeypot lead for variant {}", request.variant());
            return new LeadResponse(null, Instant.now());
        }
        Lead saved = repository.save(LeadMapper.toEntity(request));
        log.info("New lead {} from variant {}", saved.getId(), saved.getVariant());
        return LeadMapper.toResponse(saved);
    }
}

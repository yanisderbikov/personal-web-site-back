package com.derbikov.landing.service;

import com.derbikov.landing.dto.LeadRequest;
import com.derbikov.landing.dto.LeadResponse;

public interface LeadService {

    /** Saves a lead from the landing form. Honeypot submissions are accepted but not stored. */
    LeadResponse create(LeadRequest request);
}

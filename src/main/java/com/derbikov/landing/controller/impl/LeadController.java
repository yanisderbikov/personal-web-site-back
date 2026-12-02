package com.derbikov.landing.controller.impl;

import com.derbikov.landing.controller.LeadApi;
import com.derbikov.landing.dto.LeadRequest;
import com.derbikov.landing.dto.LeadResponse;
import com.derbikov.landing.service.LeadService;
import org.springframework.web.bind.annotation.RestController;

@RestController
class LeadController implements LeadApi {

    private final LeadService leadService;

    LeadController(LeadService leadService) {
        this.leadService = leadService;
    }

    @Override
    public LeadResponse create(LeadRequest request) {
        return leadService.create(request);
    }
}

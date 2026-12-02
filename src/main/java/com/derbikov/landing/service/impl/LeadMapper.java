package com.derbikov.landing.service.impl;

import com.derbikov.landing.dto.LeadRequest;
import com.derbikov.landing.dto.LeadResponse;
import com.derbikov.landing.model.Lead;

final class LeadMapper {

    private LeadMapper() {
    }

    static Lead toEntity(LeadRequest r) {
        Lead lead = new Lead();
        lead.setName(r.name().strip());
        lead.setEmail(r.email().strip().toLowerCase());
        lead.setMarket(r.market().strip());
        lead.setCurrentTool(blankToNull(r.currentTool()));
        lead.setVariant(r.variant());
        lead.setPagePath(blankToNull(r.pagePath()));
        lead.setReferrer(blankToNull(r.referrer()));
        lead.setUtmSource(blankToNull(r.utmSource()));
        lead.setUtmMedium(blankToNull(r.utmMedium()));
        lead.setUtmCampaign(blankToNull(r.utmCampaign()));
        return lead;
    }

    static LeadResponse toResponse(Lead lead) {
        return new LeadResponse(lead.getId(), lead.getCreatedAt());
    }

    private static String blankToNull(String s) {
        return s == null || s.isBlank() ? null : s.strip();
    }
}

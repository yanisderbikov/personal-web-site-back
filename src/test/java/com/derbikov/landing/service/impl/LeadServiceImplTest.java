package com.derbikov.landing.service.impl;

import com.derbikov.landing.dto.LeadRequest;
import com.derbikov.landing.dto.LeadResponse;
import com.derbikov.landing.model.Lead;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.Instant;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class LeadServiceImplTest {

    private final LeadRepository repository = mock(LeadRepository.class);
    private final LeadServiceImpl service = new LeadServiceImpl(repository);

    @Test
    void savesNormalizedLead() {
        UUID id = UUID.randomUUID();
        when(repository.save(any(Lead.class))).thenAnswer(inv -> {
            Lead l = inv.getArgument(0);
            l.setId(id);
            l.setCreatedAt(Instant.parse("2026-12-02T10:00:00Z"));
            return l;
        });

        LeadResponse response = service.create(request(" Sarah@Example.COM ", "  ", null));

        ArgumentCaptor<Lead> saved = ArgumentCaptor.forClass(Lead.class);
        verify(repository).save(saved.capture());
        assertThat(saved.getValue().getEmail()).isEqualTo("sarah@example.com");
        assertThat(saved.getValue().getCurrentTool()).isNull();
        assertThat(saved.getValue().getVariant()).isEqualTo("keyfolio");
        assertThat(response.id()).isEqualTo(id);
    }

    @Test
    void dropsHoneypotSubmissions() {
        LeadResponse response = service.create(request("bot@spam.io", "Zillow", "http://spam.io"));

        verify(repository, never()).save(any());
        assertThat(response.id()).isNull();
    }

    private static LeadRequest request(String email, String tool, String website) {
        return new LeadRequest("Sarah Mitchell", email, "Miami, FL", tool, "keyfolio",
                "/agents", null, "instagram", null, null, website);
    }
}

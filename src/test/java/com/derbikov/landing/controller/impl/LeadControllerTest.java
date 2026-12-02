package com.derbikov.landing.controller.impl;

import com.derbikov.landing.dto.LeadRequest;
import com.derbikov.landing.dto.LeadResponse;
import com.derbikov.landing.service.LeadService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LeadController.class)
class LeadControllerTest {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private LeadService leadService;

    @Test
    void createsLead() throws Exception {
        UUID id = UUID.randomUUID();
        when(leadService.create(any(LeadRequest.class))).thenReturn(new LeadResponse(id, Instant.now()));

        mvc.perform(post("/api/leads").contentType(MediaType.APPLICATION_JSON).content("""
                        {"name":"Sarah Mitchell","email":"sarah@example.com","market":"Miami, FL","variant":"keyfolio"}
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(id.toString()));
    }

    @Test
    void rejectsInvalidLeadWithProblemDetail() throws Exception {
        mvc.perform(post("/api/leads").contentType(MediaType.APPLICATION_JSON).content("""
                        {"name":"","email":"not-an-email","market":"Miami","variant":"Bad Variant!"}
                        """))
                .andExpect(status().isBadRequest())
                .andExpect(header().string("Content-Type", MediaType.APPLICATION_PROBLEM_JSON_VALUE));

        verify(leadService, never()).create(any());
    }

    @Test
    void allowsLandingOriginPreflight() throws Exception {
        mvc.perform(options("/api/leads")
                        .header("Origin", "http://localhost:5050")
                        .header("Access-Control-Request-Method", "POST")
                        .header("Access-Control-Request-Headers", "Content-Type"))
                .andExpect(status().isOk())
                .andExpect(header().string("Access-Control-Allow-Origin", "http://localhost:5050"));
    }
}

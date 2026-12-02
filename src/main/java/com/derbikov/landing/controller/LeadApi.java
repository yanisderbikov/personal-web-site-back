package com.derbikov.landing.controller;

import com.derbikov.landing.dto.LeadRequest;
import com.derbikov.landing.dto.LeadResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

@RequestMapping("/api/leads")
public interface LeadApi {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    LeadResponse create(@Valid @RequestBody LeadRequest request);
}

package com.derbikov.landing.service.impl;

import com.derbikov.landing.model.Lead;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

interface LeadRepository extends JpaRepository<Lead, UUID> {
}

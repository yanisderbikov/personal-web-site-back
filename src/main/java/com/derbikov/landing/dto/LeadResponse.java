package com.derbikov.landing.dto;

import java.time.Instant;
import java.util.UUID;

public record LeadResponse(UUID id, Instant createdAt) {
}

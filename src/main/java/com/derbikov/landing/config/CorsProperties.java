package com.derbikov.landing.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

/** Origins of the landing pages that may post forms to this backend. */
@ConfigurationProperties("app.cors")
public record CorsProperties(List<String> allowedOrigins) {

    public CorsProperties {
        allowedOrigins = allowedOrigins == null ? List.of() : List.copyOf(allowedOrigins);
    }
}

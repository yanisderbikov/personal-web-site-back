package com.derbikov.landing.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Body of the landing form. {@code website} is a honeypot: it is hidden on the page,
 * so only bots fill it in.
 */
public record LeadRequest(
        @NotBlank @Size(max = 200) String name,
        @NotBlank @Email @Size(max = 320) String email,
        @NotBlank @Size(max = 200) String market,
        @Size(max = 500) String currentTool,
        @NotBlank @Pattern(regexp = "[a-z0-9-]{1,50}") String variant,
        @Size(max = 500) String pagePath,
        @Size(max = 1000) String referrer,
        @Size(max = 200) String utmSource,
        @Size(max = 200) String utmMedium,
        @Size(max = 200) String utmCampaign,
        @Size(max = 200) String website
) {
}

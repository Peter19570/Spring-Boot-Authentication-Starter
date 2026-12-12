package com.example.authstarter.features.auth.dto.request;

import jakarta.validation.constraints.NotBlank;

public record MagicLinkVerifyRequest(
        @NotBlank(message = "Magic link token cannot be empty")
        String token
) {}

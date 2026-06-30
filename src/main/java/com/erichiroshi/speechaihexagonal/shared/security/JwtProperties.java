package com.erichiroshi.speechaihexagonal.shared.security;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "spring.security.jwt")
public record JwtProperties(
        @NotBlank String secret,
        @NotNull Long expiration,
        @NotNull Long refreshExpiration
) {
}


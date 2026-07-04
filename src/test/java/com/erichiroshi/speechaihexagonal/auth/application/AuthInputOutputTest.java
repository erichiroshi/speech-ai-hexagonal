package com.erichiroshi.speechaihexagonal.auth.application;

import com.erichiroshi.speechaihexagonal.auth.application.input.AuthenticationInput;
import com.erichiroshi.speechaihexagonal.auth.application.input.RefreshTokenInput;
import com.erichiroshi.speechaihexagonal.auth.application.output.AuthenticationOutput;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Auth — Input/Output DTOs")
class AuthInputOutputTest {

    @Test
    @DisplayName("AuthenticationInput deve expor email e password")
    void authInputDeveTerCampos() {
        AuthenticationInput input = new AuthenticationInput("eric@example.com", "Senha123");
        assertThat(input.email()).isEqualTo("eric@example.com");
        assertThat(input.password()).isEqualTo("Senha123");
    }

    @Test
    @DisplayName("RefreshTokenInput deve expor refreshToken")
    void refreshInputDeveTerCampo() {
        RefreshTokenInput input = new RefreshTokenInput("raw-token-abc");
        assertThat(input.refreshToken()).isEqualTo("raw-token-abc");
    }

    @Test
    @DisplayName("AuthenticationOutput deve expor accessToken, refreshToken e expiresIn")
    void authOutputDeveTerCampos() {
        AuthenticationOutput output = new AuthenticationOutput("jwt-abc", "refresh-xyz", 900L);
        assertThat(output.accessToken()).isEqualTo("jwt-abc");
        assertThat(output.refreshToken()).isEqualTo("refresh-xyz");
        assertThat(output.expiresIn()).isEqualTo(900L);
    }
}

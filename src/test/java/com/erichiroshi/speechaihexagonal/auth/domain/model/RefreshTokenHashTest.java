package com.erichiroshi.speechaihexagonal.auth.domain.model;

import com.erichiroshi.speechaihexagonal.auth.domain.valueobject.RefreshTokenHash;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("TokenHash")
class RefreshTokenHashTest {

    @Test
    @DisplayName("deve criar TokenHash com 64 caracteres hexadecimais válidos")
    void deveCriarComHashValido() {
        RefreshTokenHash hash = RefreshTokenHash.of("a".repeat(64));
        assertThat(hash.value()).hasSize(64);
    }

    @Test
    @DisplayName("deve lançar exceção para hash com menos de 64 caracteres")
    void deveLancarParaHashInvalido() {
        assertThatThrownBy(() -> RefreshTokenHash.of("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("64");
    }

    @Test
    @DisplayName("deve lançar exceção para hash nulo")
    void deveLancarParaHashNulo() {
        assertThatThrownBy(() -> RefreshTokenHash.of(null))
                .isInstanceOf(IllegalArgumentException.class);
    }
}

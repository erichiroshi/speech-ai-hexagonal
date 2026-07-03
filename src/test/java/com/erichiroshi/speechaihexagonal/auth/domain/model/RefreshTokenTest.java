package com.erichiroshi.speechaihexagonal.auth.domain.model;

import com.erichiroshi.speechaihexagonal.auth.domain.valueobject.RefreshTokenHash;
import com.erichiroshi.speechaihexagonal.auth.domain.valueobject.UserId;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("RefreshToken")
class RefreshTokenTest {

    private static final UserId USER_ID    = UserId.generate();
    private static final RefreshTokenHash TOKEN_HASH = RefreshTokenHash.of("a".repeat(64));

    @Test
    @DisplayName("deve ser válido quando não expirado e não revogado")
    void deveSerValidoQuandoNaoExpiradoENaoRevogado() {
        RefreshToken token = RefreshToken.create(USER_ID, TOKEN_HASH,
                Instant.now().plus(7, ChronoUnit.DAYS));
        assertThat(token.isValid()).isTrue();
        assertThat(token.isExpired()).isFalse();
        assertThat(token.isRevoked()).isFalse();
    }

    @Test
    @DisplayName("deve ser inválido quando expirado")
    void deveSerInvalidoQuandoExpirado() {
        RefreshToken token = RefreshToken.create(USER_ID, TOKEN_HASH,
                Instant.now().minus(1, ChronoUnit.SECONDS));
        assertThat(token.isExpired()).isTrue();
        assertThat(token.isValid()).isFalse();
    }

    @Test
    @DisplayName("deve ser inválido após revogação")
    void deveSerInvalidoAposRevogacao() {
        RefreshToken token = RefreshToken.create(USER_ID, TOKEN_HASH,
                Instant.now().plus(7, ChronoUnit.DAYS));
        token.revoke();
        assertThat(token.isRevoked()).isTrue();
        assertThat(token.isValid()).isFalse();
    }
}

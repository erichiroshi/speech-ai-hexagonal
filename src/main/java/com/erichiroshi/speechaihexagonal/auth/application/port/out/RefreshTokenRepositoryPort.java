package com.erichiroshi.speechaihexagonal.auth.application.port.out;

import com.erichiroshi.speechaihexagonal.auth.domain.model.RefreshToken;
import com.erichiroshi.speechaihexagonal.auth.domain.valueobject.RefreshTokenHash;
import com.erichiroshi.speechaihexagonal.auth.domain.valueobject.UserId;

import java.util.Optional;

/**
 * Driven Port — contrato de persistência de refresh tokens.
 * Persiste e busca apenas pelo hash — nunca pelo token em texto plano.
 */
public interface RefreshTokenRepositoryPort {

    RefreshToken save(RefreshToken refreshToken);

    Optional<RefreshToken> findByRefreshTokenHash(RefreshTokenHash tokenHash);

    void revokeAllByUserId(UserId userId);
}

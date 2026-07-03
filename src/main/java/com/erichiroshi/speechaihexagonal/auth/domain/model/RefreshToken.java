package com.erichiroshi.speechaihexagonal.auth.domain.model;

import com.erichiroshi.speechaihexagonal.auth.domain.valueobject.RefreshTokenHash;
import com.erichiroshi.speechaihexagonal.auth.domain.valueobject.RefreshTokenId;
import com.erichiroshi.speechaihexagonal.auth.domain.valueobject.UserId;

import java.time.Instant;

/**
 * Entidade de domínio que representa um refresh token.
 *
 * <p>Armazena apenas o hash SHA-256 do token — nunca o valor em texto plano.
 * Isso garante que mesmo com vazamento do banco, o token original não pode
 * ser recuperado (segurança em profundidade).
 *
 * <p>Java puro — sem anotações de framework.
 */
public class RefreshToken {

    private final RefreshTokenId id;
    private final UserId userId;
    private final RefreshTokenHash tokenHash;
    private final Instant expiresAt;
    private boolean revoked;

    public RefreshToken(RefreshTokenId id, UserId userId, RefreshTokenHash tokenHash, Instant expiresAt) {
        if (userId == null) throw new IllegalArgumentException("UserId não pode ser nulo");
        if (tokenHash == null) throw new IllegalArgumentException("TokenHash não pode ser nulo");
        if (expiresAt == null) throw new IllegalArgumentException("ExpiresAt não pode ser nulo");
        this.id = id != null ? id : RefreshTokenId.generate();
        this.userId = userId;
        this.tokenHash = tokenHash;
        this.expiresAt = expiresAt;
        this.revoked = false;
    }

    public static RefreshToken create(UserId userId, RefreshTokenHash tokenHash, Instant expiresAt) {
        return new RefreshToken(RefreshTokenId.generate(), userId, tokenHash, expiresAt);
    }

    // ── Comportamento ─────────────────────────────────────────────────────────

    /**
     * Verifica se o token está expirado.
     */
    public boolean isExpired() {
        return Instant.now().isAfter(expiresAt);
    }

    /**
     * Revoga o token (Refresh Token Rotation — etapa 13.4).
     */
    public void revoke() {
        this.revoked = true;
    }

    /**
     * Verifica se o token pode ser usado (não expirado e não revogado).
     */
    public boolean isValid() {
        return !revoked && !isExpired();
    }

    // ── Getters ───────────────────────────────────────────────────────────────

    public RefreshTokenId getId() {
        return id;
    }

    public UserId getUserId() {
        return userId;
    }

    public RefreshTokenHash getTokenHash() {
        return tokenHash;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public boolean isRevoked() {
        return revoked;
    }
}

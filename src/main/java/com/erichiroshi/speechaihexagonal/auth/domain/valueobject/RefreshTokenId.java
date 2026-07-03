package com.erichiroshi.speechaihexagonal.auth.domain.valueobject;

import java.util.UUID;

public record RefreshTokenId(UUID value) {
    public RefreshTokenId {
        if (value == null) {
            throw new IllegalArgumentException("UserId não pode ser nulo");
        }
    }

    /**
     * Cria um novo UserId com UUID gerado aleatoriamente.
     */
    public static RefreshTokenId generate() {
        return new RefreshTokenId(UUID.randomUUID());
    }

    /**
     * Reconstrói um UserId a partir de um UUID existente (ex: lido do banco).
     */
    public static RefreshTokenId of(UUID value) {
        return new RefreshTokenId(value);
    }
}

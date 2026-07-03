package com.erichiroshi.speechaihexagonal.auth.domain.valueobject;

import org.jspecify.annotations.NonNull;

import java.util.UUID;

/**
 * Value Object que representa o identificador único de um usuário.
 *
 * <p>Java puro — sem anotações de framework.
 */
public record UserId(UUID value) {

    public UserId {
        if (value == null) {
            throw new IllegalArgumentException("UserId não pode ser nulo");
        }
    }

    /**
     * Cria um novo UserId com UUID gerado aleatoriamente.
     */
    public static UserId generate() {
        return new UserId(UUID.randomUUID());
    }

    /**
     * Reconstrói um UserId a partir de um UUID existente (ex: lido do banco).
     */
    public static UserId of(UUID value) {
        return new UserId(value);
    }

    @Override
    public @NonNull String toString() {
        return value.toString();
    }
}

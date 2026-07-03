package com.erichiroshi.speechaihexagonal.auth.domain.valueobject;

/**
 * Value Object que encapsula o hash SHA-256 de um refresh token.
 *
 * <p>Armazenamos apenas o hash — nunca o token em texto plano.
 * Java puro — sem anotações de framework.
 */
public record RefreshTokenHash(String value) {

    public RefreshTokenHash {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Token hash não pode ser vazio");
        }
        if (value.length() != 64) {
            throw new IllegalArgumentException("Token hash deve ter 64 caracteres hexadecimais (SHA-256)");
        }
    }

    public static RefreshTokenHash of(String sha256Hex) {
        return new RefreshTokenHash(sha256Hex);
    }
}

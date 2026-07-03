package com.erichiroshi.speechaihexagonal.auth.domain.valueobject;

/**
 * Value Object que encapsula o hash bcrypt de uma senha.
 *
 * <p>Java puro — sem anotações de framework.
 */
public record PasswordHash(String value) {

    public PasswordHash {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Hash de senha não pode ser vazio");
        }
    }

    public static PasswordHash of(String encodedPassword) {
        return new PasswordHash(encodedPassword);
    }
}

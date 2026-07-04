package com.erichiroshi.speechaihexagonal.auth.application.input;

/**
 * Dados de entrada para o caso de uso de autenticação.
 */
public record AuthenticationInput(
        String email,
        String password
) {
}

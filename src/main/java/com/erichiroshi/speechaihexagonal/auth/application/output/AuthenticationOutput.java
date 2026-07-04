package com.erichiroshi.speechaihexagonal.auth.application.output;

/**
 * Resultado do caso de uso de autenticação.
 * Carrega os tokens emitidos para o cliente.
 */
public record AuthenticationOutput(
        String accessToken,
        String refreshToken,
        long expiresIn
) {
}

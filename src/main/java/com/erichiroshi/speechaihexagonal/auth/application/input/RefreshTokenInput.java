package com.erichiroshi.speechaihexagonal.auth.application.input;

/**
 * Dados de entrada para o caso de uso de renovação de token.
 */
public record RefreshTokenInput(
        String refreshToken
) {
}

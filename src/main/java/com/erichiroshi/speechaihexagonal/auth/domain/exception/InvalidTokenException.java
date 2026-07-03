package com.erichiroshi.speechaihexagonal.auth.domain.exception;

/**
 * Lançada quando um JWT ou refresh token é inválido,
 * adulterado, expirado ou já revogado.
 */
public class InvalidTokenException extends RuntimeException {

    public InvalidTokenException(String reason) {
        super("Token inválido: " + reason);
    }
}
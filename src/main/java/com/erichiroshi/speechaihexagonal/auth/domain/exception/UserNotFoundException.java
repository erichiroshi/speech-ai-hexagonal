package com.erichiroshi.speechaihexagonal.auth.domain.exception;

/**
 * Lançada quando um usuário não é encontrado pelo e-mail informado.
 * O mapeamento para HTTP 401 (e não 404) é responsabilidade do GlobalExceptionHandler
 * — evita enumerar usuários válidos por timing attacks.
 */
public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(String email) {
        super("Usuário não encontrado: " + email);
    }
}
package com.erichiroshi.speechaihexagonal.auth.domain.exception;

/**
 * Lançada quando as credenciais (senha) são inválidas.
 * Intencionalmente genérica — não diferencia "usuário não existe" de "senha errada"
 * para evitar enumeração de usuários.
 */
public class InvalidCredentialsException extends RuntimeException {

    public InvalidCredentialsException() {
        super("Credenciais inválidas");
    }
}
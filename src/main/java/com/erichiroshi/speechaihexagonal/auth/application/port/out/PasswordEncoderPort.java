package com.erichiroshi.speechaihexagonal.auth.application.port.out;

import com.erichiroshi.speechaihexagonal.auth.domain.valueobject.PasswordHash;

/**
 * Driven Port — contrato de codificação e verificação de senhas.
 * O domínio não conhece BCrypt ou qualquer algoritmo de hash de senha.
 */
public interface PasswordEncoderPort {

    /**
     * Codifica uma senha em texto plano.
     *
     * @param rawPassword senha em texto plano
     * @return {@link PasswordHash} com a senha codificada
     */
    PasswordHash encode(String rawPassword);

    /**
     * Verifica se a senha em texto plano corresponde ao hash armazenado.
     *
     * @param rawPassword  senha em texto plano fornecida pelo usuário
     * @param passwordHash hash armazenado
     * @return {@code true} se a senha é válida
     */
    boolean matches(String rawPassword, PasswordHash passwordHash);
}

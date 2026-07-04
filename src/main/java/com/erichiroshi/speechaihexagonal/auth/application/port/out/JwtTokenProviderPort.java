package com.erichiroshi.speechaihexagonal.auth.application.port.out;

import com.erichiroshi.speechaihexagonal.auth.domain.model.User;

/**
 * Driven Port — contrato de emissão e validação de tokens JWT.
 * O domínio e os use cases não conhecem JJWT ou qualquer biblioteca JWT.
 */
public interface JwtTokenProviderPort {

    /**
     * Emite um access token JWT para o usuário autenticado.
     *
     * @param user usuário autenticado
     * @return token JWT assinado
     */
    String generateAccessToken(User user);

    /**
     * Emite um access token JWT para o usuário autenticado.
     *
     * @param user usuário autenticado
     * @return token JWT assinado
     */
    String generateRefreshToken(User user);

    /**
     * Valida a assinatura e a expiração do token.
     *
     * @param token JWT em texto plano
     * @return {@code true} se o token é válido
     */
    boolean validate(String token);

    /**
     * Extrai o e-mail (subject) de um JWT válido.
     *
     * @param token JWT em texto plano
     * @return e-mail do usuário
     * @throws com.erichiroshi.speechaihexagonal.auth.domain.exception.InvalidTokenException se o token for inválido, expirado ou adulterado
     */
    String extractSubject(String token);

    /**
     * Retorna o tempo de expiração do access token em segundos.
     */
    long getExpirationSeconds(String token);
}

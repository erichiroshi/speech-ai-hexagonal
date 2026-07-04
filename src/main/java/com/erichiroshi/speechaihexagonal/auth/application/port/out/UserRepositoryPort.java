package com.erichiroshi.speechaihexagonal.auth.application.port.out;

import com.erichiroshi.speechaihexagonal.auth.domain.model.User;

import java.util.Optional;

/**
 * Driven Port — contrato de persistência de usuários.
 * O use case não conhece JPA, PostgreSQL ou qualquer detalhe de infra.
 */
public interface UserRepositoryPort {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    User save(User user);
}

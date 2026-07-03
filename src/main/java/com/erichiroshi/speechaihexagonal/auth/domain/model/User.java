package com.erichiroshi.speechaihexagonal.auth.domain.model;

import com.erichiroshi.speechaihexagonal.auth.domain.valueobject.PasswordHash;
import com.erichiroshi.speechaihexagonal.auth.domain.valueobject.UserId;

import java.util.Collections;
import java.util.Set;

/**
 * Entidade de domínio que representa um usuário autenticável.
 *
 * <p>Java puro — sem anotações de framework, Spring Security ou JPA.
 *
 * <p>Implementada como classe (não record) pois acumulará comportamento
 * nas próximas etapas: {@code isActive()}, {@code hasRole()}, {@code matchesPassword()}.
 */
public class User {

    private final UserId id;
    private final String email;
    private final PasswordHash passwordHash;
    private final Set<Role> roles;
    private final boolean active;

    public User(UserId id, String email, PasswordHash passwordHash, Set<Role> roles) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("E-mail não pode ser vazio");
        }
        if (passwordHash == null) {
            throw new IllegalArgumentException("Hash de senha não pode ser nulo");
        }
        if (roles == null || roles.isEmpty()) {
            throw new IllegalArgumentException("Usuário deve ter ao menos um papel (role)");
        }
        this.id = id != null ? id : UserId.generate();
        this.email = email.toLowerCase().strip();
        this.passwordHash = passwordHash;
        this.roles = Collections.unmodifiableSet(roles);
        this.active = true;
    }

    // ── Factory ──────────────────────────────────────────────────────────────

    public static User create(String email, PasswordHash passwordHash, Set<Role> roles) {
        return new User(UserId.generate(), email, passwordHash, roles);
    }

    // ── Comportamento ─────────────────────────────────────────────────────────

    public boolean hasRole(Role role) {
        return roles.contains(role);
    }

    public boolean isActive() {
        return active;
    }

    // ── Getters ───────────────────────────────────────────────────────────────

    public UserId getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public PasswordHash getPasswordHash() {
        return passwordHash;
    }

    public Set<Role> getRoles() {
        return roles;
    }
}
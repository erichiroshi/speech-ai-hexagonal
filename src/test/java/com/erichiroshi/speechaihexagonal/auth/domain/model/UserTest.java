package com.erichiroshi.speechaihexagonal.auth.domain.model;

import com.erichiroshi.speechaihexagonal.auth.domain.valueobject.PasswordHash;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DisplayName("User")
class UserTest {

    private static User validUser() {
        return User.create(
                "eric@example.com",
                PasswordHash.of("{bcrypt}$2a$10$abcdefghij"),
                Set.of(Role.USER));
    }

    @Test
    @DisplayName("deve criar usuário com dados válidos")
    void deveCriarUsuarioValido() {
        User user = validUser();
        assertThat(user.getEmail()).isEqualTo("eric@example.com");
        assertThat(user.getRoles()).containsExactly(Role.USER);
        assertThat(user.isActive()).isTrue();
        assertThat(user.getId()).isNotNull();
    }

    @Test
    @DisplayName("deve normalizar e-mail para lowercase")
    void deveNormalizarEmail() {
        User user = User.create("ERIC@EXAMPLE.COM",
                PasswordHash.of("{bcrypt}$2a$10$abc"), Set.of(Role.USER));
        assertThat(user.getEmail()).isEqualTo("eric@example.com");
    }

    @Test
    @DisplayName("deve lançar exceção para e-mail vazio")
    void deveLancarParaEmailVazio() {
        assertThatThrownBy(() -> User.create("", PasswordHash.of("{bcrypt}$2a$10$abc"), Set.of(Role.USER)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("E-mail");
    }

    @Test
    @DisplayName("deve lançar exceção quando roles está vazio")
    void deveLancarParaRolesVazio() {
        assertThatThrownBy(() -> User.create("a@b.com", PasswordHash.of("{bcrypt}$2a$10$abc"), Set.of()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("role");
    }

    @Test
    @DisplayName("hasRole deve retornar verdadeiro para role presente")
    void deveRetornarTrueParaRolePresente() {
        assertThat(validUser().hasRole(Role.USER)).isTrue();
        assertThat(validUser().hasRole(Role.ADMIN)).isFalse();
    }
}

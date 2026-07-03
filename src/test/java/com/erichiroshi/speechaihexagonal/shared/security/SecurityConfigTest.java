package com.erichiroshi.speechaihexagonal.shared.security;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.ConfigDataApplicationContextInitializer;
import org.springframework.context.ApplicationContext;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Testes do setup base de segurança — etapa 13.1.
 *
 * <p>Valida que os beans de segurança essenciais são registrados corretamente
 * sem subir o contexto completo da aplicação.
 *
 * <p>Nota: {@code AuthenticationManager} será testado na etapa 13.6,
 * quando o {@code UserDetailsService} estiver disponível no contexto.
 */
@SpringJUnitConfig
@ContextConfiguration(
        classes = {
                SecurityConfig.class,
                HttpSecurityConfig.class
        },
        initializers = ConfigDataApplicationContextInitializer.class
)
@EnableConfigurationProperties({JwtProperties.class, CorsProperties.class})
class SecurityConfigTest {

    @Autowired
    private ApplicationContext applicationContext;

    @Autowired(required = false)
    private PasswordEncoder passwordEncoder;

    @Autowired(required = false)
    private SecurityFilterChain securityFilterChain;

    @Test
    @DisplayName("Deve garantir que o contexto isolado de segurança carrega sem erros")
    void contextLoads() {
        assertThat(applicationContext).isNotNull();
    }

    @Test
    @DisplayName("Deve garantir que o Bean PasswordEncoder foi registrado")
    void passwordEncoderBeanShouldBePresent() {
        assertThat(passwordEncoder)
                .withFailMessage("O Bean PasswordEncoder não foi inicializado no contexto.")
                .isNotNull();
    }

    @Test
    @DisplayName("Deve garantir que o Bean SecurityFilterChain foi registrado")
    void securityFilterChainBeanShouldBePresent() {
        assertThat(securityFilterChain)
                .withFailMessage("O Bean SecurityFilterChain não foi inicializado no contexto.")
                .isNotNull();
    }

    @Test
    @DisplayName("Deve garantir que o PasswordEncoder consegue codificar e verificar senha")
    void passwordEncoderShouldEncodeAndMatch() {
        assertThat(passwordEncoder).isNotNull();
        String raw = "MinhaSenh@123";
        String encoded = passwordEncoder.encode(raw);
        assertThat(passwordEncoder.matches(raw, encoded)).isTrue();
        assertThat(encoded).isNotEqualTo(raw);
    }
}

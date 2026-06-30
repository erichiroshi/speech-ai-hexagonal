package com.erichiroshi.speechaihexagonal.shared.security;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.ConfigDataApplicationContextInitializer;
import org.springframework.context.ApplicationContext;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import static org.assertj.core.api.Assertions.assertThat;

@SpringJUnitConfig
@ContextConfiguration(
        classes = {
                SecurityConfig.class,
                SecurityFilterChain.class
        },
        initializers = ConfigDataApplicationContextInitializer.class // Carrega o application.yml para ler as propriedades
)
@EnableConfigurationProperties({JwtProperties.class, CorsProperties.class})
class SecurityConfigTest {

    @Autowired
    private ApplicationContext applicationContext;

    @Autowired(required = false)
    private PasswordEncoder passwordEncoder;

    @Autowired(required = false)
    private AuthenticationManager authenticationManager;

    @Test
    @DisplayName("Deve garantir que o contexto isolado de segurança carrega sem erros")
    void contextLoads() {
        assertThat(applicationContext).isNotNull();
    }

    @Test
    @DisplayName("Deve garantir que o Bean do PasswordEncoder foi registrado")
    void passwordEncoderBeanShouldBePresent() {
        assertThat(passwordEncoder)
                .withFailMessage("O Bean PasswordEncoder não foi inicializado no contexto.")
                .isNotNull();
    }

    @Test
    @DisplayName("Deve garantir que o Bean do AuthenticationManager foi registrado")
    void authenticationManagerBeanShouldBePresent() {
        assertThat(authenticationManager)
                .withFailMessage("O Bean AuthenticationManager não foi inicializado no contexto.")
                .isNotNull();
    }
}

package com.erichiroshi.speechaihexagonal.shared.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Configuração central dos beans de segurança.
 *
 * <p>Separada de {@link HttpSecurityConfig} para facilitar testes isolados:
 * {@code PasswordEncoder} e {@code AuthenticationManager} podem ser testados
 * sem subir a cadeia HTTP completa.
 *
 * <p>{@code @EnableMethodSecurity} habilita {@code @PreAuthorize} nas portas
 * de entrada — a autorização por role é aplicada nos ports, não nos controllers.
 */
@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    /**
     * Expõe o {@link AuthenticationManager} como bean para uso nos use cases.
     *
     * <p>Depende de um {@code UserDetailsService} no contexto — disponível a
     * partir da etapa 13.6 ({@code JwtAuthenticationProvider}).
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
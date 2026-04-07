package br.com.matheusdiniz.organizationapi.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Desabilita a proteção CSRF (necessário para APIs REST que vão usar JWT no futuro)
                .csrf(AbstractHttpConfigurer::disable)
                // Configura as regras de acesso das rotas
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/health").permitAll() // Libera o endpoint de health para todos
                        .anyRequest().authenticated() // Qualquer outra rota exigirá autenticação
                );

        return http.build();
    }
}
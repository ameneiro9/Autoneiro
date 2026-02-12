package com.tfg.coches.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll()) // permite todas las rutas
                .csrf(csrf -> csrf.disable()) // desactiva CSRF para POST/PUT/DELETE
                .httpBasic(httpBasic -> httpBasic.disable()); // desactiva autenticación básica

        return http.build();
    }
}

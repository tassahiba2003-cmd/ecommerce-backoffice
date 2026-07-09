package com.supdevinci.ecommerce_backoffice.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;

    public SecurityConfig(JwtAuthFilter jwtAuthFilter) {
        this.jwtAuthFilter = jwtAuthFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // On désactive la protection CSRF car on utilise des jetons JWT
            .csrf(csrf -> csrf.disable())
            
            // On indique qu'on ne garde pas de session en mémoire (API REST)
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            
            // Configuration des autorisations selon ton cahier des charges
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/").permitAll() // La racine publique
                .requestMatchers("/api/auth/**").permitAll() // Inscription et connexion publiques
                .requestMatchers(HttpMethod.GET, "/api/products/**").permitAll() // Lecture des produits publique
                
                .requestMatchers("/api/admin/**").hasAuthority("ADMIN") // Accès réservé aux Admins
                
                .requestMatchers("/api/user/**", "/api/orders/**").authenticated() // Utilisateurs connectés
                
                .anyRequest().authenticated()
            )
            
            // On ajoute notre filtre JWT avant le filtre classique de Spring Security
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
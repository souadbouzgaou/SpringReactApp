package com.projet.SpringDataRest.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // Désactive CSRF (sinon blocage POST)
                .cors(cors -> {}) // Active CORS
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/voitures/**").permitAll() // Autorise les routes voitures
                        .anyRequest().permitAll() // Autorise tout le reste
                )
                .httpBasic(httpBasic -> {}); // Optionnel : permet test avec curl
        return http.build();
    }

    // Configuration CORS globale
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins("http://localhost:3000")
                        .allowedMethods("GET", "POST", "PUT", "DELETE")
                        .allowedHeaders("*");
            }
        };
    }
}

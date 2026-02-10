package com.michaelf.commitquest.config;

import com.michaelf.commitquest.component.OAuthLoginSuccessHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, OAuthLoginSuccessHandler successHandler) {
        http
                .csrf
                        (AbstractHttpConfigurer::disable) // Disable CSRF protection (csrf -> csrf.disable())
                .authorizeHttpRequests
                        (auth -> auth.requestMatchers("/api/auth/**").permitAll()
                                .anyRequest().authenticated())
                .oauth2Login
                        (oauth -> oauth.successHandler(successHandler));
        return http.build();
    }
}
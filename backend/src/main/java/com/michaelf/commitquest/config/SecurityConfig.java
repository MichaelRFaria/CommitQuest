package com.michaelf.commitquest.config;

import com.michaelf.commitquest.component.OAuthLoginSuccessHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

// spring boot security configuration with two goals: prevent security errors, and enforce security
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, OAuthLoginSuccessHandler successHandler) {
        http
                .csrf
                        (AbstractHttpConfigurer::disable) // Disable CSRF protection (csrf -> csrf.disable())
                .authorizeHttpRequests
                        (auth -> auth.requestMatchers("/api/analytics/**").permitAll() // required for profile/leaderboard pages
                                .requestMatchers("/api/users/{id}", "/api/users/number-of-users").permitAll() // required for profile/leaderboard pages
                                .anyRequest().authenticated()) // protect all other endpoints from unauthenticated users
                .oauth2Login
                        (oauth -> oauth.successHandler(successHandler)) // on successful OAuth authentication, execute custom success handler
                .logout((logout) -> logout.logoutUrl("/logout")
                        .logoutSuccessUrl("http://localhost:3000")
                        .deleteCookies("JSESSIONID"))
                .sessionManagement((session) -> session.invalidSessionUrl("/")); // redirect to home page on session expiry
        return http.build();
    }
}
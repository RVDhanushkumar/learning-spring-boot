package com.codewithd.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // ponytail: everything open + csrf off so the REST/JWT endpoints work.
    // No JWT filter is wired yet, so "protecting" routes would do nothing real.
    // Add a JwtUtil-based OncePerRequestFilter here and swap permitAll for
    // authenticated() once you actually want to enforce the tokens.
    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth.anyRequest().permitAll());
        return http.build();
    }
}

package com.lgvt.candidate_service.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
        @Autowired
        private JwtFilter jwtAuthenticationFilter;

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
                httpSecurity.csrf(csrf -> csrf.disable());
                httpSecurity.authorizeHttpRequests(requests -> requests
                                .requestMatchers(
                                                "/api/candidates/election/{electionId}",
                                                "/api/candidates/{id}")
                                .hasAuthority("ADMIN")
                                .requestMatchers("/api/candidates/election/{electionId}/location")
                                .permitAll()
                                .requestMatchers("/api/candidates/exists/{id}").permitAll()
                                .anyRequest().authenticated());
                httpSecurity.addFilterBefore(jwtAuthenticationFilter,
                                org.springframework.security.web.authentication.AnonymousAuthenticationFilter.class);
                // httpSecurity.authorizeHttpRequests(requests ->
                // requests.anyRequest().permitAll());
                return httpSecurity.build();
        }
}
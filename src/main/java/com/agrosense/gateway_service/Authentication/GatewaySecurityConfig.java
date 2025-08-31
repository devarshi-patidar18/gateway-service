package com.agrosense.gateway_service.Authentication;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class GatewaySecurityConfig {

    @Bean
    public SecurityWebFilterChain springSecurityFilterChain(ServerHttpSecurity http) {
        http
            .csrf(ServerHttpSecurity.CsrfSpec::disable) // Disable CSRF for APIs
            .authorizeExchange(exchange -> exchange
                .pathMatchers("/eureka/**").permitAll() // allow Eureka
                .pathMatchers("/auth/**").permitAll()   // allow auth endpoints (if any)
                .anyExchange().permitAll()              // allow everything for now
            );
        return http.build();
    }
}

package com.rohitkunta.api_gateway.config;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.NimbusReactiveJwtDecoder;
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Value ( "${jwt.secret}" )
    private String secret;

    @Bean
    public SecurityWebFilterChain securityWebFilterChain ( ServerHttpSecurity http ) {
        http.csrf( csrf -> csrf.disable() )
                .authorizeExchange( exchanges -> exchanges
                        // Public endpoints - no authentication required
                        .pathMatchers( "/auth/**" ).permitAll()
                        // Actuator endpoints (optional - for health checks)
                        .pathMatchers( "/actuator/**" ).permitAll()
                        // All other endpoints require authentication
                        .anyExchange().authenticated() )
                // Configure JWT validation for OAuth2 Resource Server
                .oauth2ResourceServer( oauth2 -> oauth2.jwt( jwt -> jwt.jwtDecoder( jwtDecoder() ) ) );

        return http.build();
    }

    @Bean
    public ReactiveJwtDecoder jwtDecoder () {
        // Create HMAC-SHA256 secret key from the secret string
        SecretKey key = new SecretKeySpec( secret.getBytes(), "HmacSHA256" );
        return NimbusReactiveJwtDecoder.withSecretKey( key ).macAlgorithm( MacAlgorithm.HS256 ).build();
    }

}

package com.rohitkunta.auth_service.security;

import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.io.IOException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    public JwtAuthenticationFilter ( final JwtUtil jwtUtil ) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected void doFilterInternal ( final HttpServletRequest request, final HttpServletResponse response,
            final FilterChain chain ) throws ServletException, IOException, java.io.IOException {

        final String authHeader = request.getHeader( HttpHeaders.AUTHORIZATION );
        String username = null;
        String jwt = null;

        if ( authHeader != null && authHeader.startsWith( "Bearer " ) ) {
            jwt = authHeader.substring( 7 );
            username = jwtUtil.extractUsername( jwt );
        }

        if ( username != null && SecurityContextHolder.getContext().getAuthentication() == null ) {
            if ( jwtUtil.isTokenValid( jwt ) ) {
                final List<SimpleGrantedAuthority> authorities = jwtUtil.extractRoles( jwt ).stream()
                        .map( SimpleGrantedAuthority::new ).toList();
                final UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken( username,
                        null, authorities );
                SecurityContextHolder.getContext().setAuthentication( auth );
            }
        }
        chain.doFilter( request, response );
    }

}

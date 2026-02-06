package com.rohitkunta.auth_service.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.rohitkunta.requests.AuthenticationRequest;

@Service
public class JwtService {
    @Autowired
    private AuthenticationManager    authenticationManager;
    @Autowired
    private CustomUserDetailsService userDetailsService;
    @Autowired
    private JwtUtil                  jwtUtil;

    public String createJwtToken ( final AuthenticationRequest request ) throws Exception {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken( request.getUsername(), request.getPassword() ) );
        final UserDetails userDetails = userDetailsService.loadUserByUsername( request.getUsername() );
        return jwtUtil.generateToken( userDetails );
    }
}

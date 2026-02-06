package com.rohitkunta.auth_service.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rohitkunta.auth_service.entity.User;
import com.rohitkunta.auth_service.security.JwtService;
import com.rohitkunta.auth_service.service.UserService;
import com.rohitkunta.requests.AuthenticationRequest;
import com.rohitkunta.requests.JwtAuthResponse;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping ( "/auth" )
@RequiredArgsConstructor
public class AuthController {

    private final JwtService    jwtService;

    private final UserService   userService;

    private static final Logger LOGGER = LoggerFactory.getLogger( AuthController.class );

    @PostMapping ( "/login" )
    public ResponseEntity< ? > login ( @RequestBody final AuthenticationRequest request ) throws Exception {
        LOGGER.info( "login request" );
        final String jwt = jwtService.createJwtToken( request );
        return ResponseEntity.ok( new JwtAuthResponse( jwt ) );
    }

    @PostMapping ( "/signup" )
    public ResponseEntity< ? > signup ( @RequestBody final User user ) {

        if ( userService.findByUsername( user.getUsername() ) != null ) {
            LOGGER.info( "user signup request FAILED, username taken: {}", user.getUsername() );
            return ResponseEntity.badRequest().body( "Username is already taken." );
        }
        LOGGER.info( "user signup request SUCCESS, username: {}", user.getUsername() );
        userService.save( user );
        return ResponseEntity.ok( "User registered successfully." );
    }
}

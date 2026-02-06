package com.rohitkunta.auth_service.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.rohitkunta.auth_service.entity.User;
import com.rohitkunta.auth_service.repository.UserRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository  userRepository;

    private final PasswordEncoder passwordEncoder;

    public User save ( final User user ) {
        user.setPassword( passwordEncoder.encode( user.getPassword() ) );
        return userRepository.save( user );
    }

    public User findByUsername ( final String username ) {
        return userRepository.findByUsername( username );
    }
}

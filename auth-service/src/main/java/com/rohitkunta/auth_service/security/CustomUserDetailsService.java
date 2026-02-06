package com.rohitkunta.auth_service.security;

import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.rohitkunta.auth_service.entity.User;
import com.rohitkunta.auth_service.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername ( String username ) {
        User user = userRepository.findByUsername( username );
        if ( user == null ) {
            throw new UsernameNotFoundException( "User not found: " + username );
        }

        List<SimpleGrantedAuthority> authorities = List.of( new SimpleGrantedAuthority( "ROLE_" + user.getRole() ) );
        return new org.springframework.security.core.userdetails.User( user.getUsername(), user.getPassword(),
                authorities );
    }

}

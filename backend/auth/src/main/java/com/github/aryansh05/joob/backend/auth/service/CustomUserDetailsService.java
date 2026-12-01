package com.github.aryansh05.joob.backend.auth.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.github.aryansh05.joob.backend.auth.entity.CustomUserDetails;
import com.github.aryansh05.joob.backend.auth.entity.User;
import com.github.aryansh05.joob.backend.auth.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class CustomUserDetailsService implements UserDetailsService{
    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository
        .findByEmail(username)
        .orElseThrow(() -> new UsernameNotFoundException(username));
        
        return new CustomUserDetails(user);
    }
    
}

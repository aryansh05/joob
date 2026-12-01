package com.github.aryansh05.joob.backend.auth.service;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.github.aryansh05.joob.backend.auth.entity.Role;
import com.github.aryansh05.joob.backend.auth.entity.User;
import com.github.aryansh05.joob.backend.auth.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    

    public ResponseEntity<String> register(String email, String password){
        if(userRepository.existsByEmail(email)){
            throw new IllegalArgumentException("Email already exists!");
        }
        User user = User.builder()
        .email(email)
        .password(passwordEncoder.encode(password))
        .role(Role.USER)
        .build();

        userRepository.save(user);

        return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully!");
    }

    public ResponseEntity<String> login(String email, String password){
        if(!userRepository.existsByEmail(email)){
            throw new BadCredentialsException("Invalid email or password!");
        }

        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));

        return ResponseEntity.status(HttpStatus.ACCEPTED).body("User logedin Successfully!");
    }
    
}

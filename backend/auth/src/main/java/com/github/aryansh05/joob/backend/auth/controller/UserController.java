package com.github.aryansh05.joob.backend.auth.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.aryansh05.joob.backend.auth.dto.request.UserDetailsRequest;
import com.github.aryansh05.joob.backend.auth.service.UserService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController 
@RequiredArgsConstructor 
@RequestMapping ("/auth/user/api")
public class UserController {
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody UserDetailsRequest request) {
        return userService.register(request.email(), request.password());
    }
    
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserDetailsRequest request) {
        return userService.login(request.email(), request.password());
    }
}

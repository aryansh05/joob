package com.github.aryansh05.joob.backend.auth.config;

import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.github.aryansh05.joob.backend.auth.entity.CustomUserDetails;
import com.github.aryansh05.joob.backend.auth.service.AttemptsProtection;
import com.github.aryansh05.joob.backend.auth.service.CustomUserDetailsService;

import lombok.RequiredArgsConstructor;

@Component 
@RequiredArgsConstructor 
public class CustomAuthenticationProvider implements AuthenticationProvider {
    private final AttemptsProtection attemptsProtection;
    private final CustomUserDetailsService customUserDetailsService;
    private final PasswordEncoder passwordEncoder;

    @Override
    public @Nullable Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String email = authentication.getName();
        String password = (String) authentication.getCredentials();

        if(attemptsProtection.isLocked(email)){
            throw new BadCredentialsException("You have been temporarily locked due to too many failed attempts!");
        }

        CustomUserDetails user = (CustomUserDetails) customUserDetailsService.loadUserByUsername(email);

        if(user == null || !passwordEncoder.matches(password, user.getPassword())){
            attemptsProtection.loginFail(email);
            throw new BadCredentialsException("Invalid email or password");
        }

        attemptsProtection.loginSuccess(email);

        return new UsernamePasswordAuthenticationToken(email, password, user.getAuthorities());
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }
    
}

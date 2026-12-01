package com.github.aryansh05.joob.backend.auth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor  
public class SecurityConfig {
    private final CustomAuthenticationProvider customAuthenticationProvider;

    @Bean 
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean 
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{
        httpSecurity
        .csrf((csrf) -> csrf.disable())
        .authorizeHttpRequests((auth) -> auth
            .requestMatchers("/login")
            .permitAll()
            .anyRequest().authenticated())
        .formLogin((form)-> form
            .loginPage("/login")
            .permitAll()
            .defaultSuccessUrl("/home", true))
        .logout((logout) -> logout
            .invalidateHttpSession(true)
            .clearAuthentication(true)
            .permitAll())
        .httpBasic((httpBasic) -> httpBasic.disable())
        .authenticationProvider(customAuthenticationProvider);

        return httpSecurity.build();
    }
}

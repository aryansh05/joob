package com.github.aryansh05.joob.backend.auth.dto.request;

public record UserDetailsRequest(
    String email,
    String password
) {
    
}

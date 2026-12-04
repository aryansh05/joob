package com.github.aryansh05.joob.backend.auth.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties (prefix = "app")
public record AppProperties (
    Security security, 
    Frontend frontend){
    public record Security(
        int maxAttempt,
        long lockTime
    ) {}
    public record Frontend(
        String url
    ) {}
}

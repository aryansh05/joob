package com.github.aryansh05.joob.backend.auth.service;

import org.springframework.stereotype.Service;

import com.github.aryansh05.joob.backend.auth.config.AppProperties;
import com.github.aryansh05.joob.backend.auth.entity.Attempts;
import com.github.aryansh05.joob.backend.auth.repository.AttemptsRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service 
@Transactional 
@RequiredArgsConstructor 
public class AttemptsProtection {
    private final AttemptsRepository attemptsRepository;
    private final AppProperties appProperties;

    private Attempts getOrCreate(String email){
        Attempts userAttempts = attemptsRepository
        .findByEmail(email)
        .orElseGet(()-> {
            Attempts tempAttempts = Attempts.builder()
            .email(email)
            .attempts(0)
            .lockTime(0)
            .build();
            return tempAttempts;
        });

        return userAttempts;
    }

    public void loginSuccess(String email){
        Attempts userAttempts = getOrCreate(email);
        userAttempts.setAttempts(0);
        userAttempts.setLockTime(0);
        attemptsRepository.save(userAttempts);
    }

    public void loginFail(String email){
        int maxAttempt = appProperties.security().maxAttempt();
        long lockTime = appProperties.security().lockTime();

        Attempts userAttempts = getOrCreate(email);
        long currTime = System.currentTimeMillis();
        long lockedTime = userAttempts.getLockTime();

        if(lockedTime > 0 && currTime > lockedTime){
            userAttempts.setAttempts(0);
            userAttempts.setLockTime(0);
        }
        
        int attempts = userAttempts.getAttempts()+1;
        userAttempts.setAttempts(attempts);
        if(attempts >= maxAttempt){
            userAttempts.setLockTime(currTime + lockTime);
        }
        
        attemptsRepository.save(userAttempts);
    }

    public boolean isLocked(String email){
        Attempts userAttempts = getOrCreate(email);
        long lockedTime = userAttempts.getLockTime();
        if(lockedTime == 0) {
            return false;
        }
        if(System.currentTimeMillis() > lockedTime){
            userAttempts.setAttempts(0);
            userAttempts.setLockTime(0);
            attemptsRepository.save(userAttempts);
            return false;
        }

        return true;
    }
}

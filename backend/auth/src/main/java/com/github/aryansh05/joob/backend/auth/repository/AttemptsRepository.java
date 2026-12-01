package com.github.aryansh05.joob.backend.auth.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import com.github.aryansh05.joob.backend.auth.entity.Attempts;

import jakarta.persistence.LockModeType;

public interface AttemptsRepository extends JpaRepository<Attempts, UUID>{
    @Lock (LockModeType.PESSIMISTIC_WRITE)
    Optional<Attempts> findByEmail(String email);
}

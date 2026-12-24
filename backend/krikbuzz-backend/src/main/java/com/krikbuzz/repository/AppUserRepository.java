package com.krikbuzz.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.krikbuzz.entity.AppUser;

public interface AppUserRepository
        extends JpaRepository<AppUser, Long> {

    Optional<AppUser> findByEmail(String email);

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);
}
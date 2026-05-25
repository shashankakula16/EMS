package com.ems.repository;

import com.ems.model.AdminUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * ADMIN USER REPOSITORY
 * File: src/main/java/com/ems/repository/AdminUserRepository.java
 *
 * Used by Spring Security to load admin user during login.
 */
@Repository
public interface AdminUserRepository extends JpaRepository<AdminUser, Long> {

    // Spring Security calls this to find user by username during login
    Optional<AdminUser> findByUsername(String username);

    // Check if username already exists
    boolean existsByUsername(String username);
}

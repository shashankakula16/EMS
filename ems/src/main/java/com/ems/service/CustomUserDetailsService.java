package com.ems.service;

import com.ems.model.AdminUser;
import com.ems.repository.AdminUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

/**
 * CUSTOM USER DETAILS SERVICE
 * File: src/main/java/com/ems/service/CustomUserDetailsService.java
 *
 * Spring Security calls loadUserByUsername() automatically when admin submits the login form.
 * We look up the admin from MySQL and return their details to Spring Security.
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private AdminUserRepository adminUserRepository;

    /**
     * Spring Security calls this method automatically during login.
     * We find the admin in the database and return a UserDetails object.
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        // Find admin user in MySQL
        AdminUser adminUser = adminUserRepository.findByUsername(username)
                .orElseThrow(() ->
                    new UsernameNotFoundException("No admin found with username: " + username)
                );

        // Check if account is active
        if (!adminUser.isActive()) {
            throw new UsernameNotFoundException("Account is disabled: " + username);
        }

        // Return Spring Security's User object
        // (username, hashed-password, list-of-roles)
        return new User(
                adminUser.getUsername(),
                adminUser.getPassword(),
                Collections.singletonList(
                    new SimpleGrantedAuthority(adminUser.getRole())
                )
        );
    }
}

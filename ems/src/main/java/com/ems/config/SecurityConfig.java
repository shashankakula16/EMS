package com.ems.config;

import com.ems.service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * SPRING SECURITY CONFIGURATION
 * File: src/main/java/com/ems/config/SecurityConfig.java
 *
 * Defines:
 *   - Which pages are public (login page)
 *   - Which pages need login (everything else)
 *   - Login form URL
 *   - Logout behaviour
 *   - Password encoder (BCrypt)
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private CustomUserDetailsService customUserDetailsService;

    /**
     * BCryptPasswordEncoder - hashes passwords before saving.
     * BCrypt is industry-standard for password hashing.
     * Plain text "admin123" becomes something like "$2a$10$xyz..."
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Authentication Provider - tells Spring Security:
     *   "Load users from our database, check passwords with BCrypt"
     */
    @Bean
    public DaoAuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(customUserDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    /**
     * Main Security Rules - defines what is allowed and what needs login.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .authenticationProvider(authenticationProvider())

            .authorizeHttpRequests(auth -> auth
                // These pages are PUBLIC - anyone can access
                .requestMatchers("/login", "/css/**", "/js/**", "/images/**").permitAll()
                // Everything else REQUIRES login
                .anyRequest().authenticated()
            )

            // Login form configuration
            .formLogin(form -> form
                .loginPage("/login")               // Our custom login page
                .loginProcessingUrl("/login")      // Form posts to this URL
                .defaultSuccessUrl("/dashboard", true)  // Go here after login
                .failureUrl("/login?error=true")   // Go here if login fails
                .usernameParameter("username")     // HTML input name
                .passwordParameter("password")     // HTML input name
                .permitAll()
            )

            // Logout configuration
            .logout(logout -> logout
                .logoutUrl("/logout")              // Logout URL
                .logoutSuccessUrl("/login?logout=true") // After logout
                .invalidateHttpSession(true)       // Destroy session
                .clearAuthentication(true)
                .permitAll()
            );

        return http.build();
    }
}

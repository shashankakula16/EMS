package com.ems.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * LOGIN CONTROLLER
 * File: src/main/java/com/ems/controller/LoginController.java
 *
 * Handles the login and logout pages.
 * Spring Security handles the actual authentication automatically.
 */
@Controller
public class LoginController {

    /**
     * Show the login page.
     * GET /login
     *
     * @param error  - set to "true" when login fails (wrong password)
     * @param logout - set to "true" after successful logout
     */
    @GetMapping("/login")
    public String loginPage(
            @RequestParam(value = "error",  required = false) String error,
            @RequestParam(value = "logout", required = false) String logout,
            Model model) {

        if (error != null) {
            model.addAttribute("errorMessage", "Invalid username or password. Please try again.");
        }

        if (logout != null) {
            model.addAttribute("logoutMessage", "You have been logged out successfully.");
        }

        return "login"; // → templates/login.html
    }
}

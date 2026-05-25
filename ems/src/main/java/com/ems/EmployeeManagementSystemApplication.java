package com.ems;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * MAIN ENTRY POINT
 * File: src/main/java/com/ems/EmployeeManagementSystemApplication.java
 *
 * Run this class as "Spring Boot App" in Spring Tool Suite.
 * Then open browser: http://localhost:8080
 */
@SpringBootApplication
public class EmployeeManagementSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmployeeManagementSystemApplication.class, args);
        System.out.println("==============================================");
        System.out.println("  Employee Management System is RUNNING!");
        System.out.println("  Open: http://localhost:8080");
        System.out.println("  Admin Login: admin / admin123");
        System.out.println("==============================================");
    }
}

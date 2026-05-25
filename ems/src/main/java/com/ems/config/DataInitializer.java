package com.ems.config;

import com.ems.model.AdminUser;
import com.ems.model.Employee;
import com.ems.repository.AdminUserRepository;
import com.ems.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DATA INITIALIZER
 * File: src/main/java/com/ems/config/DataInitializer.java
 *
 * Runs ONCE when the application starts.
 * Creates the default admin account and sample employees if the DB is empty.
 *
 * Default Admin:
 *   Username: admin
 *   Password: admin123
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private AdminUserRepository adminUserRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        createDefaultAdmin();
        createSampleEmployees();
    }

    // -------------------------------------------------------
    // Create default admin user if not already present
    // -------------------------------------------------------
    private void createDefaultAdmin() {
        if (!adminUserRepository.existsByUsername("admin")) {

            AdminUser admin = new AdminUser();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123")); // BCrypt hash
            admin.setFullName("System Administrator");
            admin.setRole("ROLE_ADMIN");
            admin.setActive(true);

            adminUserRepository.save(admin);
            System.out.println("✅ Default admin created  →  username: admin  |  password: admin123");
        }
    }

    // -------------------------------------------------------
    // Create 5 sample employees if table is empty
    // -------------------------------------------------------
    private void createSampleEmployees() {
        if (employeeRepository.count() == 0) {

            Employee e1 = new Employee("EMP-0001", "Rahul", "Sharma",
                    "rahul.sharma@company.com", "9876543210", "Male",
                    LocalDate.of(1992, 5, 15), "123 MG Road, Bangalore",
                    "Engineering", "Senior Developer",
                    new BigDecimal("85000"), LocalDate.of(2020, 1, 10), "Active");

            Employee e2 = new Employee("EMP-0002", "Priya", "Patel",
                    "priya.patel@company.com", "9876543211", "Female",
                    LocalDate.of(1994, 8, 22), "456 Park Street, Mumbai",
                    "Human Resources", "HR Manager",
                    new BigDecimal("75000"), LocalDate.of(2019, 3, 1), "Active");

            Employee e3 = new Employee("EMP-0003", "Arun", "Kumar",
                    "arun.kumar@company.com", "9876543212", "Male",
                    LocalDate.of(1990, 11, 30), "789 Anna Salai, Chennai",
                    "Finance", "Finance Analyst",
                    new BigDecimal("70000"), LocalDate.of(2021, 6, 15), "Active");

            Employee e4 = new Employee("EMP-0004", "Deepa", "Nair",
                    "deepa.nair@company.com", "9876543213", "Female",
                    LocalDate.of(1996, 2, 14), "321 Banjara Hills, Hyderabad",
                    "Marketing", "Marketing Executive",
                    new BigDecimal("60000"), LocalDate.of(2022, 9, 1), "Active");

            Employee e5 = new Employee("EMP-0005", "Vikram", "Singh",
                    "vikram.singh@company.com", "9876543214", "Male",
                    LocalDate.of(1991, 7, 7), "654 Sector 18, Noida",
                    "Engineering", "Full Stack Developer",
                    new BigDecimal("90000"), LocalDate.of(2020, 4, 20), "Inactive");

            employeeRepository.save(e1);
            employeeRepository.save(e2);
            employeeRepository.save(e3);
            employeeRepository.save(e4);
            employeeRepository.save(e5);

            System.out.println("✅ 5 sample employees created in the database.");
        }
    }
}

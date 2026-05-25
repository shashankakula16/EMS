package com.ems.service;

import com.ems.model.Employee;
import com.ems.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * EMPLOYEE SERVICE - All business logic lives here.
 * File: src/main/java/com/ems/service/EmployeeService.java
 *
 * Controller calls Service → Service calls Repository → Repository talks to DB.
 */
@Service
public class EmployeeService {

    // Spring auto-injects the repository
    @Autowired
    private EmployeeRepository employeeRepository;

    // ==========================================
    // GET ALL EMPLOYEES
    // ==========================================
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // ==========================================
    // GET EMPLOYEE BY DATABASE ID
    // ==========================================
    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }

    // ==========================================
    // SEARCH EMPLOYEES
    // ==========================================
    public List<Employee> searchEmployees(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return employeeRepository.findAll();
        }
        return employeeRepository.searchByKeyword(keyword.trim());
    }

    // ==========================================
    // ADD NEW EMPLOYEE
    // ==========================================
    public Employee addEmployee(Employee employee) {

        // Check duplicate email
        if (employeeRepository.existsByEmail(employee.getEmail())) {
            throw new RuntimeException("Email '" + employee.getEmail() + "' already exists!");
        }

        // Auto-generate employee ID like EMP-0001, EMP-0002 ...
        employee.setEmployeeId(generateEmployeeId());

        return employeeRepository.save(employee);
    }

    // ==========================================
    // UPDATE EXISTING EMPLOYEE
    // ==========================================
    public Employee updateEmployee(Long id, Employee updatedEmployee) {

        // Find the existing employee in DB
        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        // Check email is not taken by someone else
        if (employeeRepository.existsByEmailAndIdNot(updatedEmployee.getEmail(), id)) {
            throw new RuntimeException("Email '" + updatedEmployee.getEmail() + "' is already used by another employee!");
        }

        // Update fields one by one (NO Lombok - manual)
        existing.setFirstName(updatedEmployee.getFirstName());
        existing.setLastName(updatedEmployee.getLastName());
        existing.setEmail(updatedEmployee.getEmail());
        existing.setPhone(updatedEmployee.getPhone());
        existing.setGender(updatedEmployee.getGender());
        existing.setDateOfBirth(updatedEmployee.getDateOfBirth());
        existing.setAddress(updatedEmployee.getAddress());
        existing.setDepartment(updatedEmployee.getDepartment());
        existing.setDesignation(updatedEmployee.getDesignation());
        existing.setSalary(updatedEmployee.getSalary());
        existing.setJoiningDate(updatedEmployee.getJoiningDate());
        existing.setStatus(updatedEmployee.getStatus());

        return employeeRepository.save(existing);
    }

    // ==========================================
    // DELETE EMPLOYEE
    // ==========================================
    public void deleteEmployee(Long id) {

        // Make sure employee exists before deleting
        if (!employeeRepository.existsById(id)) {
            throw new RuntimeException("Employee not found with id: " + id);
        }

        employeeRepository.deleteById(id);
    }

    // ==========================================
    // DASHBOARD COUNTS
    // ==========================================
    public long getTotalCount() {
        return employeeRepository.count();
    }

    public long getActiveCount() {
        return employeeRepository.countByStatus("Active");
    }

    public long getInactiveCount() {
        return employeeRepository.countByStatus("Inactive");
    }

    // ==========================================
    // PRIVATE: AUTO-GENERATE EMPLOYEE ID
    // Example: EMP-0001, EMP-0002, EMP-0003 ...
    // ==========================================
    private String generateEmployeeId() {
        int nextNumber = employeeRepository.findMaxEmployeeNumber()
                .map(n -> n + 1)
                .orElse(1);
        // Pad with zeros: 1 → 0001, 12 → 0012
        return String.format("EMP-%04d", nextNumber);
    }
}

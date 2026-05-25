package com.ems.repository;

import com.ems.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * EMPLOYEE REPOSITORY
 * File: src/main/java/com/ems/repository/EmployeeRepository.java
 *
 * Spring Data JPA automatically implements all these methods.
 * You just define the interface - no SQL needed for basic operations!
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Find employee by email (used to check duplicates)
    Optional<Employee> findByEmail(String email);

    // Find employee by auto-generated employee ID like "EMP-0001"
    Optional<Employee> findByEmployeeId(String employeeId);

    // Search employees by name or email (for search box)
    @Query("SELECT e FROM Employee e WHERE " +
           "LOWER(e.firstName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(e.lastName)  LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(e.email)     LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(e.employeeId) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Employee> searchByKeyword(@Param("keyword") String keyword);

    // Filter employees by department
    List<Employee> findByDepartment(String department);

    // Filter employees by status (Active / Inactive)
    List<Employee> findByStatus(String status);

    // Check if email already exists (used in add/update validation)
    boolean existsByEmail(String email);

    // Check if email exists for a different employee (used during update)
    @Query("SELECT COUNT(e) > 0 FROM Employee e WHERE e.email = :email AND e.id <> :id")
    boolean existsByEmailAndIdNot(@Param("email") String email, @Param("id") Long id);

    // Get the highest employee number to generate next employee ID
    @Query("SELECT MAX(CAST(SUBSTRING(e.employeeId, 5) AS int)) FROM Employee e")
    Optional<Integer> findMaxEmployeeNumber();

    // Count employees by department (for dashboard stats)
    long countByDepartment(String department);

    // Count active employees
    long countByStatus(String status);
}

package com.ems.controller;

import com.ems.model.Employee;
import com.ems.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * EMPLOYEE CONTROLLER
 * File: src/main/java/com/ems/controller/EmployeeController.java
 *
 * Handles all web requests related to employees.
 * Each method maps a URL to a Thymeleaf HTML template.
 *
 * URL Map:
 *   GET  /dashboard          → Dashboard with stats
 *   GET  /employees          → List all employees
 *   GET  /employees/add      → Show Add Employee form
 *   POST /employees/add      → Save new employee
 *   GET  /employees/edit/{id}→ Show Edit form
 *   POST /employees/update/{id} → Save updated employee
 *   GET  /employees/delete/{id} → Delete employee
 *   GET  /employees/view/{id}   → View employee profile
 */
@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // ==========================================
    // DASHBOARD
    // GET /dashboard
    // ==========================================
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalEmployees", employeeService.getTotalCount());
        model.addAttribute("activeEmployees", employeeService.getActiveCount());
        model.addAttribute("inactiveEmployees", employeeService.getInactiveCount());
        model.addAttribute("recentEmployees", employeeService.getAllEmployees()
                .stream().limit(5).toList());
        return "dashboard"; // → templates/dashboard.html
    }

    // ==========================================
    // LIST ALL EMPLOYEES
    // GET /employees
    // ==========================================
    @GetMapping("/employees")
    public String listEmployees(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String department,
            @RequestParam(required = false) String status,
            Model model) {

        List<Employee> employees;

        if (keyword != null && !keyword.trim().isEmpty()) {
            employees = employeeService.searchEmployees(keyword);
            model.addAttribute("keyword", keyword);
        } else {
            employees = employeeService.getAllEmployees();
        }

        model.addAttribute("employees", employees);
        model.addAttribute("totalCount", employees.size());
        return "employees/list"; // → templates/employees/list.html
    }

    // ==========================================
    // SHOW ADD EMPLOYEE FORM
    // GET /employees/add
    // ==========================================
    @GetMapping("/employees/add")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new Employee()); // empty form object
        model.addAttribute("pageTitle", "Add New Employee");
        return "employees/form"; // → templates/employees/form.html
    }

    // ==========================================
    // SAVE NEW EMPLOYEE
    // POST /employees/add
    // ==========================================
    @PostMapping("/employees/add")
    public String saveEmployee(
            @Valid @ModelAttribute("employee") Employee employee,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {

        // If validation errors exist, go back to the form
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Add New Employee");
            return "employees/form";
        }

        try {
            employeeService.addEmployee(employee);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Employee " + employee.getFirstName() + " added successfully!");
        } catch (RuntimeException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("pageTitle", "Add New Employee");
            return "employees/form";
        }

        return "redirect:/employees"; // Go back to employee list
    }

    // ==========================================
    // SHOW EDIT EMPLOYEE FORM
    // GET /employees/edit/{id}
    // ==========================================
    @GetMapping("/employees/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model,
                               RedirectAttributes redirectAttributes) {

        Employee employee = employeeService.getEmployeeById(id).orElse(null);

        if (employee == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Employee not found!");
            return "redirect:/employees";
        }

        model.addAttribute("employee", employee);
        model.addAttribute("pageTitle", "Edit Employee: " + employee.getFullName());
        return "employees/form"; // Reuse same form for add and edit
    }

    // ==========================================
    // UPDATE EMPLOYEE
    // POST /employees/update/{id}
    // ==========================================
    @PostMapping("/employees/update/{id}")
    public String updateEmployee(
            @PathVariable Long id,
            @Valid @ModelAttribute("employee") Employee employee,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Edit Employee");
            return "employees/form";
        }

        try {
            employeeService.updateEmployee(id, employee);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Employee updated successfully!");
        } catch (RuntimeException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("pageTitle", "Edit Employee");
            return "employees/form";
        }

        return "redirect:/employees";
    }

    // ==========================================
    // DELETE EMPLOYEE
    // GET /employees/delete/{id}
    // ==========================================
    @GetMapping("/employees/delete/{id}")
    public String deleteEmployee(@PathVariable Long id,
                                 RedirectAttributes redirectAttributes) {
        try {
            employeeService.deleteEmployee(id);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Employee deleted successfully!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/employees";
    }

    // ==========================================
    // VIEW EMPLOYEE PROFILE
    // GET /employees/view/{id}
    // ==========================================
    @GetMapping("/employees/view/{id}")
    public String viewEmployee(@PathVariable Long id, Model model,
                               RedirectAttributes redirectAttributes) {

        Employee employee = employeeService.getEmployeeById(id).orElse(null);

        if (employee == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Employee not found!");
            return "redirect:/employees";
        }

        model.addAttribute("employee", employee);
        return "employees/view"; // → templates/employees/view.html
    }

    // ==========================================
    // ROOT REDIRECT
    // GET / → redirect to /dashboard
    // ==========================================
    @GetMapping("/")
    public String root() {
        return "redirect:/dashboard";
    }
}

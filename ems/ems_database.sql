-- =============================================
-- EMPLOYEE MANAGEMENT SYSTEM
-- MySQL Workbench SQL Script
-- Run this FIRST before starting Spring Boot
-- =============================================

-- Step 1: Create the database
CREATE DATABASE IF NOT EXISTS ems_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

-- Step 2: Use the database
USE ems_db;

-- Step 3: Drop old tables if they exist (clean start)
DROP TABLE IF EXISTS employees;
DROP TABLE IF EXISTS admin_users;

-- =============================================
-- TABLE: admin_users
-- Stores admin login credentials
-- =============================================
CREATE TABLE admin_users (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    username   VARCHAR(100) NOT NULL UNIQUE,
    password   VARCHAR(255) NOT NULL,
    full_name  VARCHAR(100),
    role       VARCHAR(50)  DEFAULT 'ROLE_ADMIN',
    is_active  BOOLEAN      DEFAULT TRUE
);

-- =============================================
-- TABLE: employees
-- Stores all employee records
-- =============================================
CREATE TABLE employees (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    employee_id   VARCHAR(20)    UNIQUE,
    first_name    VARCHAR(50)    NOT NULL,
    last_name     VARCHAR(50)    NOT NULL,
    email         VARCHAR(100)   NOT NULL UNIQUE,
    phone         VARCHAR(20),
    gender        VARCHAR(10),
    date_of_birth DATE,
    address       VARCHAR(300),
    department    VARCHAR(100)   NOT NULL,
    designation   VARCHAR(100)   NOT NULL,
    salary        DECIMAL(12,2)  NOT NULL,
    joining_date  DATE,
    status        VARCHAR(20)    DEFAULT 'Active'
);

-- =============================================
-- INSERT: Default Admin User
-- Username : admin
-- Password : admin123  (BCrypt hashed)
-- =============================================
INSERT INTO admin_users (username, password, full_name, role, is_active)
VALUES (
    'admin',
    '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBpwTTyVHzpyHi',
    'System Administrator',
    'ROLE_ADMIN',
    TRUE
);

-- =============================================
-- INSERT: 5 Sample Employees
-- =============================================
INSERT INTO employees (employee_id, first_name, last_name, email, phone, gender,
                       date_of_birth, address, department, designation,
                       salary, joining_date, status)
VALUES
('EMP-0001', 'Rahul',  'Sharma', 'rahul.sharma@company.com',  '9876543210', 'Male',
 '1992-05-15', '123 MG Road, Bangalore',        'Engineering',     'Senior Developer',    85000.00, '2020-01-10', 'Active'),

('EMP-0002', 'Priya',  'Patel',  'priya.patel@company.com',   '9876543211', 'Female',
 '1994-08-22', '456 Park Street, Mumbai',        'Human Resources', 'HR Manager',          75000.00, '2019-03-01', 'Active'),

('EMP-0003', 'Arun',   'Kumar',  'arun.kumar@company.com',    '9876543212', 'Male',
 '1990-11-30', '789 Anna Salai, Chennai',         'Finance',         'Finance Analyst',     70000.00, '2021-06-15', 'Active'),

('EMP-0004', 'Deepa',  'Nair',   'deepa.nair@company.com',    '9876543213', 'Female',
 '1996-02-14', '321 Banjara Hills, Hyderabad',    'Marketing',       'Marketing Executive', 60000.00, '2022-09-01', 'Active'),

('EMP-0005', 'Vikram', 'Singh',  'vikram.singh@company.com',  '9876543214', 'Male',
 '1991-07-07', '654 Sector 18, Noida',            'Engineering',     'Full Stack Developer',90000.00, '2020-04-20', 'Inactive');

-- =============================================
-- VERIFY: Check tables were created correctly
-- =============================================
SELECT 'admin_users' AS table_name, COUNT(*) AS total_rows FROM admin_users
UNION ALL
SELECT 'employees',                  COUNT(*)               FROM employees;

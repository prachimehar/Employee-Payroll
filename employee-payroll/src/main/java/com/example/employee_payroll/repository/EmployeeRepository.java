package com.example.employee_payroll.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.employee_payroll.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {}
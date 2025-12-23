package com.example.employee_payroll.service;

import org.springframework.stereotype.Service;
import com.example.employee_payroll.dto.EmployeeDTO;
import com.example.employee_payroll.entity.Employee;
import com.example.employee_payroll.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    // Add employee and auto-calculate tax/netPay
    public Employee addEmployee(EmployeeDTO dto) {
        double tax = calculateTax(dto.getSalary());
        double netPay = dto.getSalary() - tax;

        Employee employee = Employee.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .salary(dto.getSalary())
                .tax(tax)
                .netPay(netPay)
                .build();

        return employeeRepository.save(employee);
    }

    // Get all employees
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // Get employee by ID
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id).orElse(null);
    }

    // Update employee details
    public Employee updateEmployee(Long id, EmployeeDTO dto) {
        Employee existing = getEmployeeById(id);
        if (existing != null) {
            double tax = calculateTax(dto.getSalary());
            double netPay = dto.getSalary() - tax;

            existing.setName(dto.getName());
            existing.setEmail(dto.getEmail());
            existing.setSalary(dto.getSalary());
            existing.setTax(tax);
            existing.setNetPay(netPay);

            return employeeRepository.save(existing);
        }
        return null;
    }

    // Delete employee
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

    // Tax logic
    private double calculateTax(double salary) {
        if (salary <= 50000) return 0;
        else if (salary <= 100000) return salary * 0.10;
        else return salary * 0.20;
    }
}

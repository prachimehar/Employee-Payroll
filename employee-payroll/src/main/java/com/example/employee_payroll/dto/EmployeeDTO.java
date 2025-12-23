package com.example.employee_payroll.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeDTO {
    private String name;
    private String email;
    private Double salary;

}

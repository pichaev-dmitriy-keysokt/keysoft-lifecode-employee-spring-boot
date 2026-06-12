package com.example.employeeapi.service;

import com.example.employeeapi.dto.EmployeeResponse;
import com.example.employeeapi.model.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    public EmployeeResponse toResponse(Employee employee) {
        return new EmployeeResponse(
                employee.getName(),
                employee.getSurname(),
                employee.getPassportNumber(),
                employee.getPassportDate(),
                employee.getSalary()
        );
    }
}

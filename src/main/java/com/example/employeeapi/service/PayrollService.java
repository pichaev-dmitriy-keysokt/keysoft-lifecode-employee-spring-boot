package com.example.employeeapi.service;

import com.example.employeeapi.dto.EmployeeResponse;
import com.example.employeeapi.dto.SalaryUpdateRequest;
import com.example.employeeapi.model.Employee;
import com.example.employeeapi.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

@Service
public class PayrollService {

    private final EmployeeService employeeService;
    private final EmployeeRepository repository;
    private final EmployeeMapper mapper;

    public PayrollService(EmployeeService employeeService, EmployeeRepository repository, EmployeeMapper mapper) {
        this.employeeService = employeeService;
        this.repository = repository;
        this.mapper = mapper;
    }

    public EmployeeResponse updateSalary(Long employeeId, SalaryUpdateRequest request) {
        Employee employee = employeeService.getExistingEmployee(employeeId);
        employee.setSalary(request.salary());
        return mapper.toResponse(repository.save(employee));
    }
}

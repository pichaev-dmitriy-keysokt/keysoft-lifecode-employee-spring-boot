package com.example.employeeapi.service;

import com.example.employeeapi.dto.EmployeeResponse;
import com.example.employeeapi.dto.PassportUpdateRequest;
import com.example.employeeapi.model.Employee;
import com.example.employeeapi.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

@Service
public class PassportService {

    private final EmployeeService employeeService;
    private final EmployeeRepository repository;
    private final EmployeeMapper mapper;

    public PassportService(EmployeeService employeeService, EmployeeRepository repository, EmployeeMapper mapper) {
        this.employeeService = employeeService;
        this.repository = repository;
        this.mapper = mapper;
    }

    public EmployeeResponse updatePassport(Long employeeId, PassportUpdateRequest request) {
        Employee employee = employeeService.getExistingEmployee(employeeId);
        employee.setPassportNumber(request.passportNumber());
        employee.setPassportDate(request.passportDate());
        return mapper.toResponse(repository.save(employee));
    }
}

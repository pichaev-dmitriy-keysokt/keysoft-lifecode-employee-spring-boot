package com.example.employeeapi.service;

import com.example.employeeapi.dto.CreateEmployeeRequest;
import com.example.employeeapi.dto.EmployeeResponse;
import com.example.employeeapi.exception.EmployeeNotFoundException;
import com.example.employeeapi.model.Employee;
import com.example.employeeapi.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;
    private final EmployeeMapper mapper;

    public EmployeeService(EmployeeRepository repository, EmployeeMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public EmployeeResponse create(CreateEmployeeRequest request) {
        Employee employee = new Employee(
                null,
                request.name(),
                request.surname(),
                request.passportNumber(),
                request.passportDate(),
                request.salary()
        );

        return mapper.toResponse(repository.save(employee));
    }

    public EmployeeResponse getById(Long id) {
        return mapper.toResponse(getExistingEmployee(id));
    }

    public Employee getExistingEmployee(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));
    }
}

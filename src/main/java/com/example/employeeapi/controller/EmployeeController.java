package com.example.employeeapi.controller;

import com.example.employeeapi.dto.CreateEmployeeRequest;
import com.example.employeeapi.dto.EmployeeResponse;
import com.example.employeeapi.dto.PassportUpdateRequest;
import com.example.employeeapi.dto.SalaryUpdateRequest;
import com.example.employeeapi.service.EmployeeService;
import com.example.employeeapi.service.PassportService;
import com.example.employeeapi.service.PayrollService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;
    private final PayrollService payrollService;
    private final PassportService passportService;

    public EmployeeController(EmployeeService employeeService, PayrollService payrollService, PassportService passportService) {
        this.employeeService = employeeService;
        this.payrollService = payrollService;
        this.passportService = passportService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeeResponse create(@Valid @RequestBody CreateEmployeeRequest request) {
        return employeeService.create(request);
    }

    @GetMapping("/{id}")
    public EmployeeResponse getById(@PathVariable Long id) {
        return employeeService.getById(id);
    }

    @PatchMapping("/{id}/salary")
    public EmployeeResponse updateSalary(@PathVariable Long id, @Valid @RequestBody SalaryUpdateRequest request) {
        return payrollService.updateSalary(id, request);
    }

    @PatchMapping("/{id}/passport")
    public EmployeeResponse updatePassport(@PathVariable Long id, @Valid @RequestBody PassportUpdateRequest request) {
        return passportService.updatePassport(id, request);
    }
}

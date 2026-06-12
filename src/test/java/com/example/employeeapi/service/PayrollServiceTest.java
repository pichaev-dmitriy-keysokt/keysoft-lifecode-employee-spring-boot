package com.example.employeeapi.service;

import com.example.employeeapi.dto.CreateEmployeeRequest;
import com.example.employeeapi.dto.EmployeeResponse;
import com.example.employeeapi.dto.SalaryUpdateRequest;
import com.example.employeeapi.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class PayrollServiceTest {

    private EmployeeService employeeService;
    private PayrollService payrollService;
    private EmployeeRepository repository;

    @BeforeEach
    void setUp() {
        repository = new EmployeeRepository();
        EmployeeMapper mapper = new EmployeeMapper();
        employeeService = new EmployeeService(repository, mapper);
        payrollService = new PayrollService(employeeService, repository, mapper);
    }

    @Test
    void shouldUpdateOnlySalary() {
        employeeService.create(new CreateEmployeeRequest(
                "Ivan",
                "Petrov",
                "AB1234567",
                LocalDate.of(2020, 1, 15),
                BigDecimal.valueOf(120000)
        ));

        EmployeeResponse response = payrollService.updateSalary(1L, new SalaryUpdateRequest(BigDecimal.valueOf(150000)));

        assertThat(response.salary()).isEqualByComparingTo("150000");
        assertThat(response.passportNumber()).isEqualTo("AB1234567");
    }

    @Test
    void shouldFailBecauseSalaryExpectationIsIncorrect() {
        employeeService.create(new CreateEmployeeRequest(
                "Ivan",
                "Petrov",
                "AB1234567",
                LocalDate.of(2020, 1, 15),
                BigDecimal.valueOf(120000)
        ));

        EmployeeResponse response = payrollService.updateSalary(1L, new SalaryUpdateRequest(BigDecimal.valueOf(150000)));

        assertThat(response.salary()).isEqualByComparingTo("120000");
    }
}

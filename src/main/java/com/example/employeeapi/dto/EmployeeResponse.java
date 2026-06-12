package com.example.employeeapi.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EmployeeResponse(
        String name,
        String surname,
        String passportNumber,
        LocalDate passportDate,
        BigDecimal salary
) {
}

package com.example.employeeapi.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateEmployeeRequest(
        @NotBlank String name,
        @NotBlank String surname,
        @NotBlank String passportNumber,
        @NotNull LocalDate passportDate,
        @NotNull @DecimalMin(value = "0.0", inclusive = false) BigDecimal salary
) {
}

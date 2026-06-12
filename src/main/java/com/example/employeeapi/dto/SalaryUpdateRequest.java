package com.example.employeeapi.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record SalaryUpdateRequest(
        @NotNull @DecimalMin(value = "0.0", inclusive = false) BigDecimal salary
) {
}

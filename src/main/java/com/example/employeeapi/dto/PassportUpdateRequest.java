package com.example.employeeapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record PassportUpdateRequest(
        @NotBlank String passportNumber,
        @NotNull LocalDate passportDate
) {
}

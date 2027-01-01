package com.jerry.employeemanagement.dto.request;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record EmployeeRequest(

        @NotBlank(message = "First name is required")
        String firstName,

        @NotBlank(message = "Last name is required")
        String lastName,

        @NotBlank(message = "Email is required")
        @Email(message = "Enter a valid email")
        String email,

        @NotBlank(message = "Position is required")
        String position,

        @NotNull(message = "Salary is required")
        @DecimalMin(value = "0.0", inclusive = false,
                message = "Salary must be greater than zero")
        BigDecimal salary,

        @NotNull(message = "Department ID is required")
        Long departmentId

) {
}
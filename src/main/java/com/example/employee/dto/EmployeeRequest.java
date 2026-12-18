package com.example.employee.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class EmployeeRequest {

    @NotBlank(message = "Employee code is required")
    @Size(max = 255)
    private String employeeCode;

    @NotBlank(message = "Name is required")
    @Size(max = 255)
    private String fullName;

    @NotBlank
    @Email(message = "Invalid email")
    @Size(max = 255)
    private String email;

    @NotBlank
    @Size(max = 255)
    private String department;

    @NotBlank
    @Size(max = 255)
    private String designation;

    @NotNull
    private LocalDate joiningDate;

    @NotNull
    @PositiveOrZero(
        message = "Salary cannot be negative"
    )
    @Digits(integer = 10, fraction = 2)
    private BigDecimal salary;
}
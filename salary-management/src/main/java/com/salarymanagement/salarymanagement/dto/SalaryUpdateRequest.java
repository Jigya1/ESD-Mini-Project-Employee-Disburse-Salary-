package com.salarymanagement.salarymanagement.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class SalaryUpdateRequest {
    @NotNull
    @DecimalMin(value = "0.0")
    private BigDecimal basicSalary;

    @NotNull
    @DecimalMin(value = "0.0")
    private BigDecimal allowances;

    @NotNull
    @DecimalMin(value = "0.0")
    private BigDecimal deductions;
}

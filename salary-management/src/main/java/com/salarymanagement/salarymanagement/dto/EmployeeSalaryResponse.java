package com.salarymanagement.salarymanagement.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class EmployeeSalaryResponse {
    private Integer employeeSalaryId;
    private Integer employeeId;
    private String employeeName;
    private LocalDate paymentMonth;
    private LocalDate paymentDate;
    private BigDecimal amount;
    private String status;
    private String description;
}

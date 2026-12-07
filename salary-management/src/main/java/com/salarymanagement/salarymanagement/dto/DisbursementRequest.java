package com.salarymanagement.salarymanagement.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class DisbursementRequest {
    @NotNull
    private Integer employeeId;

    @NotNull
    private LocalDate paymentMonth;
}

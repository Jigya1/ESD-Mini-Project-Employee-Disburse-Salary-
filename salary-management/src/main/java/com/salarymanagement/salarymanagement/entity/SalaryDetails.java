package com.salarymanagement.salarymanagement.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "salary_details")
@Getter
@Setter
@NoArgsConstructor

public class SalaryDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "salary_details_id")
    private Integer salaryDetailsId;

    @OneToOne
    @JoinColumn(name = "employee_id", nullable = false, unique = true)
    private Employee employee;

    @Column(name = "basic_salary", nullable = false)
    private BigDecimal basicSalary;

    @Column(name = "allowances", nullable = false)
    private BigDecimal allowances;

    @Column(name = "deductions", nullable = false)
    private BigDecimal deductions;

    @Column(name = "last_updated")
    private LocalDateTime lastUpdated;
}

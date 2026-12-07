package com.salarymanagement.salarymanagement.service;

import com.salarymanagement.salarymanagement.entity.SalaryDetails;
import com.salarymanagement.salarymanagement.repository.SalaryDetailsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class SalaryDetailsService {
    private final SalaryDetailsRepository salaryDetailsRepository;

    @Transactional(readOnly = true)
    public SalaryDetails getSalaryDetails(Integer employeeId) {
        return salaryDetailsRepository
                .findByEmployeeEmployeeId(employeeId)
                .orElseThrow(() ->
                        new RuntimeException("Salary details not found"));
    }

    @Transactional
    public SalaryDetails updateSalaryDetails(
            Integer employeeId,
            BigDecimal basicSalary,
            BigDecimal allowances,
            BigDecimal deductions) {

        if (basicSalary.compareTo(BigDecimal.ZERO) < 0 ||
                allowances.compareTo(BigDecimal.ZERO) < 0 ||
                deductions.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Salary components cannot be negative");
        }

        SalaryDetails salaryDetails = getSalaryDetails(employeeId);

        salaryDetails.setBasicSalary(basicSalary);
        salaryDetails.setAllowances(allowances);
        salaryDetails.setDeductions(deductions);
        salaryDetails.setLastUpdated(LocalDateTime.now());

        return salaryDetailsRepository.save(salaryDetails);
    }
}

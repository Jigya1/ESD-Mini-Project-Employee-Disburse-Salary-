package com.salarymanagement.salarymanagement.service;

import com.salarymanagement.salarymanagement.entity.*;
import com.salarymanagement.salarymanagement.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;

@Service
@RequiredArgsConstructor
public class EmployeeSalaryService {
    private final EmployeeSalaryRepository employeeSalaryRepository;
    private final EmployeeRepository employeeRepository;
    private final SalaryDetailsRepository salaryDetailsRepository;

    @Transactional
    public EmployeeSalary disburseSalary(
            Integer employeeId,
            Integer loggedInEmployeeId,
            LocalDate paymentMonth) {

        if (employeeId.equals(loggedInEmployeeId)) {
            throw new IllegalArgumentException(
                    "You cannot disburse your own salary");
        }
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found"));

        LocalDate month = paymentMonth.withDayOfMonth(1);

        if (employeeSalaryRepository
                .existsByEmployeeEmployeeIdAndPaymentMonth(employeeId, month)) {
            throw new IllegalStateException(
                    "Salary already disbursed for this month");
        }

        LocalDate firstPayrollMonth = LocalDate.of(2026, 12, 1);

        if (month.isBefore(firstPayrollMonth)) {
            throw new IllegalArgumentException(
                    "Payment month cannot be before December 2026");
        }

        if (month.isAfter(firstPayrollMonth)) {

            LocalDate previousMonth = month.minusMonths(1);

            boolean previousMonthPaid =
                    employeeSalaryRepository
                            .existsByEmployeeEmployeeIdAndPaymentMonth(
                                    employeeId, previousMonth);

            if (!previousMonthPaid) {
                throw new IllegalStateException(
                        "Previous month's salary must be disbursed first");
            }
        }

        SalaryDetails details = salaryDetailsRepository
                .findByEmployeeEmployeeId(employeeId)
                .orElseThrow(() ->
                        new RuntimeException("Salary details not found"));
        BigDecimal netSalary = details.getBasicSalary()
                .add(details.getAllowances())
                .subtract(details.getDeductions());

        EmployeeSalary payment = new EmployeeSalary();
        payment.setEmployee(employee);
        payment.setPaymentMonth(month);
        payment.setPaymentDate(LocalDate.now());
        payment.setAmount(netSalary);
        payment.setStatus("PAID");
        payment.setDescription("Monthly salary disbursement");

        return employeeSalaryRepository.save(payment);
    }

    @Transactional
    public List<EmployeeSalary> disburseBulkSalary(
            Integer loggedInEmployeeId,
            LocalDate paymentMonth,
            List<Integer> selectedEmployeeIds) {
        if (selectedEmployeeIds == null || selectedEmployeeIds.isEmpty()) {
            throw new IllegalArgumentException(
                    "Please select at least one employee."
            );
        }

        if (selectedEmployeeIds.size() !=
                new HashSet<>(selectedEmployeeIds).size()) {
            throw new IllegalArgumentException(
                    "Duplicate employees are not allowed."
            );
        }

        List<EmployeeSalary> payments = new ArrayList<>();

        for (Integer employeeId : selectedEmployeeIds) {

            if (employeeId.equals(loggedInEmployeeId)) {
                throw new IllegalArgumentException(
                        "You cannot disburse your own salary."
                );
            }

            payments.add(disburseSalary(
                    employeeId,
                    loggedInEmployeeId,
                    paymentMonth
            ));
        }

        return payments;
    }

    @Transactional(readOnly = true)
    public List<EmployeeSalary> getPaymentHistory(Integer employeeId) {
        return employeeSalaryRepository
                .findByEmployeeEmployeeId(employeeId);
    }
}

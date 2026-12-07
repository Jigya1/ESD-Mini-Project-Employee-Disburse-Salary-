package com.salarymanagement.salarymanagement.controller;

import com.salarymanagement.salarymanagement.dto.DisbursementRequest;
import com.salarymanagement.salarymanagement.entity.Employee;
import com.salarymanagement.salarymanagement.entity.EmployeeSalary;
import com.salarymanagement.salarymanagement.repository.EmployeeRepository;
import com.salarymanagement.salarymanagement.service.EmployeeSalaryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
@PreAuthorize("@securityAccessService.isAccountsEmployee(authentication)")
public class EmployeeSalaryController {

    private final EmployeeSalaryService employeeSalaryService;
    private final EmployeeRepository employeeRepository;

    private Integer getLoggedInEmployeeId(OAuth2User user) {
        String email = user.getAttribute("email");

        Employee employee = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        return employee.getEmployeeId();
    }

    @PostMapping("/disburse")
    public EmployeeSalary disburseSalary(
            @Valid @RequestBody DisbursementRequest request,
            @AuthenticationPrincipal OAuth2User user) {

        Integer loggedInEmployeeId = getLoggedInEmployeeId(user);

        return employeeSalaryService.disburseSalary(
                request.getEmployeeId(),
                loggedInEmployeeId,
                request.getPaymentMonth()
        );
    }


    @PostMapping("/disburse/bulk")
    public List<EmployeeSalary> disburseBulkSalary(
            @RequestParam LocalDate paymentMonth,
            @RequestBody List<Integer> selectedEmployeeIds,
            @AuthenticationPrincipal OAuth2User user) {

        Integer loggedInEmployeeId = getLoggedInEmployeeId(user);

        return employeeSalaryService.disburseBulkSalary(
                loggedInEmployeeId,
                paymentMonth,
                selectedEmployeeIds
        );
    }


    @GetMapping("/history/{employeeId}")
    public List<EmployeeSalary> getPaymentHistory(
            @PathVariable Integer employeeId) {

        return employeeSalaryService.getPaymentHistory(employeeId);
    }
}

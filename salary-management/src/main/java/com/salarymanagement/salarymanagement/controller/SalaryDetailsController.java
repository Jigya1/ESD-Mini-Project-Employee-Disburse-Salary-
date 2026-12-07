package com.salarymanagement.salarymanagement.controller;

import com.salarymanagement.salarymanagement.dto.SalaryDetailsResponse;
import com.salarymanagement.salarymanagement.dto.SalaryUpdateRequest;
import com.salarymanagement.salarymanagement.entity.Employee;
import com.salarymanagement.salarymanagement.entity.SalaryDetails;
import com.salarymanagement.salarymanagement.repository.EmployeeRepository;
import com.salarymanagement.salarymanagement.service.SalaryDetailsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/salaries")
@RequiredArgsConstructor
@PreAuthorize("@securityAccessService.isAccountsEmployee(authentication)")
public class SalaryDetailsController {

    private final SalaryDetailsService salaryDetailsService;
    private final EmployeeRepository employeeRepository;

    @GetMapping("/{employeeId}")
    public SalaryDetailsResponse getSalaryDetails(
            @PathVariable Integer employeeId) {

        SalaryDetails details =
                salaryDetailsService.getSalaryDetails(employeeId);

        return convertToResponse(details);
    }

    @PutMapping("/{employeeId}")
    public SalaryDetailsResponse updateSalaryDetails(
            @PathVariable Integer employeeId,
            @Valid @RequestBody SalaryUpdateRequest request,
            Authentication authentication) {

        OAuth2User user = (OAuth2User) authentication.getPrincipal();
        String email = user.getAttribute("email");

        Employee loggedInEmployee = employeeRepository.findByEmail(email)
                .orElseThrow(() ->
                        new AccessDeniedException("Employee not found"));

        if (loggedInEmployee.getEmployeeId().equals(employeeId)) {
            throw new AccessDeniedException(
                    "You cannot update your own salary details."
            );
        }

        SalaryDetails details =
                salaryDetailsService.updateSalaryDetails(
                        employeeId,
                        request.getBasicSalary(),
                        request.getAllowances(),
                        request.getDeductions()
                );

        return convertToResponse(details);
    }

    private SalaryDetailsResponse convertToResponse(
            SalaryDetails details) {

        SalaryDetailsResponse response = new SalaryDetailsResponse();

        response.setEmployeeId(
                details.getEmployee().getEmployeeId());
        response.setBasicSalary(details.getBasicSalary());
        response.setAllowances(details.getAllowances());
        response.setDeductions(details.getDeductions());

        response.setNetSalary(
                details.getBasicSalary()
                        .add(details.getAllowances())
                        .subtract(details.getDeductions())
        );

        response.setLastUpdated(details.getLastUpdated());

        return response;
    }
}

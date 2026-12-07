package com.salarymanagement.salarymanagement.controller;

import com.salarymanagement.salarymanagement.dto.EmployeeResponse;
import com.salarymanagement.salarymanagement.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final AdminService adminService;

    @GetMapping
    @PreAuthorize("@securityAccessService.isAccountsEmployee(authentication)")
    public List<EmployeeResponse> getAllEmployees() {

        return adminService.getAllEmployees()
                .stream()
                .map(employee -> {
                    EmployeeResponse response = new EmployeeResponse();

                    response.setEmployeeId(employee.getEmployeeId());
                    response.setFirstName(employee.getFirstName());
                    response.setLastName(employee.getLastName());
                    response.setEmail(employee.getEmail());
                    response.setTitle(employee.getTitle());
                    response.setDepartmentName(employee.getDepartment().getName());
                    response.setRoleName(employee.getRole().getRoleName());

                    return response;
                })
                .toList();
    }
}

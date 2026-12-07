package com.salarymanagement.salarymanagement.controller;

import com.salarymanagement.salarymanagement.dto.EmployeeResponse;
import com.salarymanagement.salarymanagement.dto.RoleUpdateRequest;
import com.salarymanagement.salarymanagement.entity.Employee;
import com.salarymanagement.salarymanagement.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
    private final AdminService adminService;

    @GetMapping("/employees")
    public List<EmployeeResponse> getAllEmployees() {
        return adminService.getAllEmployees().stream()
                .map(this::convertToResponse)
                .toList();
    }

    @PutMapping("/employees/{employeeId}/role")
    public EmployeeResponse updateEmployeeRole(
            @PathVariable Integer employeeId,
            @RequestBody RoleUpdateRequest request) {

        Employee employee = adminService.updateEmployeeRole(
                employeeId, request.getRoleName());

        return convertToResponse(employee);
    }

    private EmployeeResponse convertToResponse(Employee employee) {
        EmployeeResponse response = new EmployeeResponse();
        response.setEmployeeId(employee.getEmployeeId());
        response.setFirstName(employee.getFirstName());
        response.setLastName(employee.getLastName());
        response.setEmail(employee.getEmail());
        response.setTitle(employee.getTitle());
        response.setDepartmentName(employee.getDepartment().getName());
        response.setRoleName(employee.getRole().getRoleName());
        return response;
    }
}

package com.salarymanagement.salarymanagement.service;

import com.salarymanagement.salarymanagement.entity.Employee;
import com.salarymanagement.salarymanagement.entity.Role;
import com.salarymanagement.salarymanagement.repository.EmployeeRepository;
import com.salarymanagement.salarymanagement.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {
    private final EmployeeRepository employeeRepository;
    private final RoleRepository roleRepository;

    @Transactional(readOnly = true)
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Transactional
    public Employee updateEmployeeRole(Integer employeeId, String roleName) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found"));

        Role role = roleRepository.findByRoleName(roleName.toUpperCase())
                .orElseThrow(() ->
                        new RuntimeException("Role not found"));

        employee.setRole(role);

        return employeeRepository.save(employee);
    }
}

package com.salarymanagement.salarymanagement.service;

import com.salarymanagement.salarymanagement.entity.Employee;
import com.salarymanagement.salarymanagement.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service("securityAccessService")
@RequiredArgsConstructor
public class SecurityAccessService {
    private final EmployeeRepository employeeRepository;

    public boolean isAccountsEmployee(Authentication authentication) {

        if (authentication == null ||
                !(authentication.getPrincipal() instanceof OAuth2User)) {
            return false;
        }

        OAuth2User user = (OAuth2User) authentication.getPrincipal();
        String email = user.getAttribute("email");

        if (email == null) {
            return false;
        }

        Employee employee = employeeRepository.findByEmail(email)
                .orElse(null);

        return employee != null
                && employee.getDepartment().getName().equalsIgnoreCase("Accounts")
                && employee.getRole().getRoleName().equalsIgnoreCase("NORMAL_USER");
    }
}

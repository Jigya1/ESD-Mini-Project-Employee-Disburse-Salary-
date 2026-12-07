package com.salarymanagement.salarymanagement.service;

import com.salarymanagement.salarymanagement.entity.Employee;
import com.salarymanagement.salarymanagement.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomOidcUserService extends OidcUserService {

    private final EmployeeRepository employeeRepository;

    @Override
    public OidcUser loadUser(
            org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest userRequest)
            throws OAuth2AuthenticationException {

        OidcUser googleUser = super.loadUser(userRequest);

        String email = googleUser.getAttribute("email");

        Boolean emailVerified = googleUser.getAttribute("email_verified");

        if (!Boolean.TRUE.equals(emailVerified)) {
            throw new OAuth2AuthenticationException(
                    new OAuth2Error("email_not_verified"),
                    "Your Google email address is not verified."
            );
        }

        Employee employee = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new OAuth2AuthenticationException(
                        new OAuth2Error("employee_not_found"),
                        "Your Google email is not registered as an employee."
                ));

        String roleName = employee.getRole().getRoleName();

        return new DefaultOidcUser(
                List.of(new SimpleGrantedAuthority("ROLE_" + roleName)),
                googleUser.getIdToken(),
                googleUser.getUserInfo(),
                "email"
        );
    }
}


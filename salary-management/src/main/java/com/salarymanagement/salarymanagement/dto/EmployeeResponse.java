package com.salarymanagement.salarymanagement.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeResponse {
    private Integer employeeId;
    private String firstName;
    private String lastName;
    private String email;
    private String title;
    private String departmentName;
    private String roleName;
}

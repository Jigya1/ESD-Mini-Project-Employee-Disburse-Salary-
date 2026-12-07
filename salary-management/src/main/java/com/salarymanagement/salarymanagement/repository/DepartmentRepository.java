package com.salarymanagement.salarymanagement.repository;

import com.salarymanagement.salarymanagement.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {
}

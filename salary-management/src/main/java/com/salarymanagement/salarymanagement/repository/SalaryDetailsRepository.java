package com.salarymanagement.salarymanagement.repository;

import com.salarymanagement.salarymanagement.entity.SalaryDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SalaryDetailsRepository extends JpaRepository<SalaryDetails, Integer>{
    Optional<SalaryDetails> findByEmployeeEmployeeId(Integer employeeId);
}

package com.salarymanagement.salarymanagement.repository;

import com.salarymanagement.salarymanagement.entity.EmployeeSalary;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface EmployeeSalaryRepository extends JpaRepository<EmployeeSalary, Integer>{
    List<EmployeeSalary> findByEmployeeEmployeeId(Integer employeeId);

    boolean existsByEmployeeEmployeeIdAndPaymentMonth(
            Integer employeeId,
            LocalDate paymentMonth
    );
}

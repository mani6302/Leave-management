package com.ashokit.employeeleavemanagement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ashokit.employeeleavemanagement.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {
       Boolean existsByempEmail(String empEmail);
       Optional<Employee> findByempEmail(String empEmail);

}

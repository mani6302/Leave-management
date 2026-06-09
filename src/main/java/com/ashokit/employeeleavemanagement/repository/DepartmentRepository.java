package com.ashokit.employeeleavemanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ashokit.employeeleavemanagement.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department,Long>{

}

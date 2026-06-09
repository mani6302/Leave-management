package com.ashokit.employeeleavemanagement.service;

import java.util.List;

import com.ashokit.employeeleavemanagement.dto.EmployeeDTO;
import com.ashokit.employeeleavemanagement.entity.Employee;

public interface EmployeeService {
	 Employee addEmployee(EmployeeDTO dto);

	    List<Employee> getAllEmployees();

	    Employee getEmployeeById(Long id);

	    String deleteEmployee(Long id);
	}



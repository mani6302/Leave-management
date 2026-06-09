package com.ashokit.employeeleavemanagement.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.ashokit.employeeleavemanagement.dto.EmployeeDTO;
import com.ashokit.employeeleavemanagement.entity.Department;
import com.ashokit.employeeleavemanagement.entity.Employee;
import com.ashokit.employeeleavemanagement.repository.DepartmentRepository;
import com.ashokit.employeeleavemanagement.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
	private final EmployeeRepository emprepo;
	private final DepartmentRepository deptrepo;

	@Override
	public Employee addEmployee(EmployeeDTO dto) {
		if(emprepo.existsByempEmail(dto.getEmail())) {
			throw new RuntimeException("Email already exist");
		}
		Department department=deptrepo.findById(dto.getDepartmentId()).orElseThrow(()->new RuntimeException("department is not found"));
		
		Employee employee=new Employee();
		employee.setEmpName(dto.getName());
		employee.setEmpEmail(dto.getEmail());
		employee.setEmpDesignation(dto.getDesignation());
		employee.setDepartment(department);
		
		return emprepo.save(employee);
	}

	@Override
	public List<Employee> getAllEmployees() {
	return	emprepo.findAll();
		
		
	}

	@Override
	public Employee getEmployeeById(Long id) {
		Optional<Employee> employe=emprepo.findById(id);
		if(employe.isPresent()) {
			return employe.get();
		}
		else {
			throw new RuntimeException("Employee is not exist");
		}
		
	
	}

	@Override
	public String deleteEmployee(Long id) {
		 emprepo.findById(id).orElseThrow(()-> new RuntimeException("resource not found"));
		
		emprepo.deleteById(id);
		return "deleted successfully";
		
		
	}

}

package com.ashokit.employeeleavemanagement.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.employeeleavemanagement.dto.EmployeeDTO;
import com.ashokit.employeeleavemanagement.entity.Employee;
import com.ashokit.employeeleavemanagement.service.EmployeeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController {
	
	private final EmployeeService empservice;
	
	@PostMapping("/employee")
	public ResponseEntity<Employee> addEmployee(@Valid @RequestBody EmployeeDTO dto){
		Employee employee=empservice.addEmployee(dto);
    return new ResponseEntity<>(employee,HttpStatus.CREATED);
    }
	
	@GetMapping("/employees")
	public ResponseEntity<List<Employee>> getAllEmployees(){
		List<Employee> employees=empservice.getAllEmployees();
		return new ResponseEntity<>(employees,HttpStatus.OK);
	}
	
	@GetMapping("/employee/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id){
	Employee employee=	empservice.getEmployeeById(id);
	return new ResponseEntity<>(employee,HttpStatus.OK);
	}
	
	@DeleteMapping("/employee/{id}")
	public ResponseEntity<String> deleteEmployee(@PathVariable Long id){
		String status=empservice.deleteEmployee(id);
		return new ResponseEntity<>(status,HttpStatus.OK);
	}

}

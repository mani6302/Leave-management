package com.ashokit.employeeleavemanagement.entity;



import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String empName;
	private String empEmail;
	private String empDesignation;
	private Integer leaveBalance=20;
	
	@ManyToOne
    @JoinColumn(name = "department_id")
	private Department department;
	
	@OneToMany(mappedBy="employee",cascade=CascadeType.ALL)
	private List<LeaveRequest> leaveRequests;

}

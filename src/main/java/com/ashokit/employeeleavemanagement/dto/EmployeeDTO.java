package com.ashokit.employeeleavemanagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {
	@NotBlank(message="name is required")
	private String name;
	@Email(message="invalid email")
	@NotBlank(message="email is required")
	private String email;
	
	@NotBlank(message="designation is required")
	private String designation;
    private Long departmentId;


}

package com.ashokit.employeeleavemanagement.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeaveRequestDTO {
	@NotNull(message="from date required")
	@FutureOrPresent(message="date can not be past")
	private LocalDate fromDate;
	
	@NotNull(message="to date is required")
	private LocalDate toDate;
	
	@NotBlank(message="reason required")
	private String reason;
	
	@NotNull(message="enter emp id")
	private Long employeeId;

}

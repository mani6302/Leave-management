package com.ashokit.employeeleavemanagement.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.employeeleavemanagement.dto.LeaveRequestDTO;
import com.ashokit.employeeleavemanagement.entity.LeaveRequest;
import com.ashokit.employeeleavemanagement.service.LeaveService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/leave")
@RequiredArgsConstructor
public class LeaveController {
	private final LeaveService leaveservice;
	
	@PostMapping("/{id}")
	 public ResponseEntity<LeaveRequest> applyLeave(@PathVariable Long id,
			 @Valid @RequestBody LeaveRequestDTO dto){
	LeaveRequest leave	= leaveservice.applyLeave(id, dto);
	return new ResponseEntity<>(leave,HttpStatus.CREATED);
	 }
	@PutMapping("/approve/{leaveid}")
	public ResponseEntity<LeaveRequest> approveLeave(@PathVariable Long leaveid){
	LeaveRequest leave	=leaveservice.approveLeave(leaveid);
	return new ResponseEntity<>(leave,HttpStatus.OK);
	}
	@PutMapping("/reject/{leaveid}")
	public ResponseEntity<LeaveRequest> rejectLeave(@PathVariable Long leaveid){
	LeaveRequest leave	=leaveservice.rejectLeave(leaveid);
	return new ResponseEntity<>(leave,HttpStatus.OK);
	}
	

}

package com.ashokit.employeeleavemanagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ashokit.employeeleavemanagement.dto.LeaveRequestDTO;
import com.ashokit.employeeleavemanagement.entity.Employee;
import com.ashokit.employeeleavemanagement.entity.LeaveRequest;
import com.ashokit.employeeleavemanagement.exception.ResourceNotFoundException;
import com.ashokit.employeeleavemanagement.repository.EmployeeRepository;
import com.ashokit.employeeleavemanagement.repository.LeaveRequestRepository;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class LeaveServiceImpl implements LeaveService {
	
	private final LeaveRequestRepository leaverepo;
	private final EmployeeRepository emprepo;

	@Override
	public LeaveRequest applyLeave(Long employeeId, LeaveRequestDTO dto) {
	Employee employee=	emprepo.findById(employeeId).orElseThrow(()->new ResourceNotFoundException("respurce not found"));
		
		LeaveRequest leave=new LeaveRequest();
		leave.setToDate(dto.getToDate());
		leave.setFromDate(dto.getFromDate());
		leave.setReason(dto.getReason());
		leave.setStatus("PENDING");
		leave.setEmployee(employee);
		return leaverepo.save(leave);
	}

	@Override
	public LeaveRequest approveLeave(Long leaveId) {
		LeaveRequest leave=leaverepo.findById(leaveId)
        .orElseThrow(() ->
                new ResourceNotFoundException( "Leave not found"));


leave.setStatus("APPROVED");

return leaverepo.save(leave);

		
	}

	@Override
	public LeaveRequest rejectLeave(Long leaveId) {
   LeaveRequest leave= leaverepo.findById(leaveId).orElseThrow(()->new ResourceNotFoundException("Resource not found"));
   leave.setStatus("REJECTED");
      return leaverepo.save(leave);
	}

}

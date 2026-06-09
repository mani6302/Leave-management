package com.ashokit.employeeleavemanagement.service;

import com.ashokit.employeeleavemanagement.dto.LeaveRequestDTO;
import com.ashokit.employeeleavemanagement.entity.LeaveRequest;

public interface LeaveService {
	LeaveRequest applyLeave(
            Long employeeId,
            LeaveRequestDTO dto);

    LeaveRequest approveLeave(Long leaveId);

    LeaveRequest rejectLeave(Long leaveId);

}

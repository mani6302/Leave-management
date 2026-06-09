package com.ashokit.employeeleavemanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ashokit.employeeleavemanagement.entity.LeaveRequest;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest,Long> {

}

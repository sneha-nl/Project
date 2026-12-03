package com.example.employee.service;

import java.util.List;

import com.example.employee.entity.EmployeeLeave;

public interface EmployeeLeaveService {

    EmployeeLeave applyLeave(EmployeeLeave employeeLeave);

    List<EmployeeLeave> getAllLeaves();

    List<EmployeeLeave> getLeavesByEmployeeId(Long employeeId);

    EmployeeLeave getLeaveById(Long id);

    EmployeeLeave updateLeaveStatus(Long id, String status);

    void deleteLeave(Long id);
}
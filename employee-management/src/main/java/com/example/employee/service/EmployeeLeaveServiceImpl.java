package com.example.employee.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.employee.entity.EmployeeLeave;
import com.example.employee.repository.EmployeeLeaveRepository;

@Service
public class EmployeeLeaveServiceImpl implements EmployeeLeaveService {

    @Autowired
    private EmployeeLeaveRepository employeeLeaveRepository;

    @Override
    public EmployeeLeave applyLeave(EmployeeLeave employeeLeave) {

        if (employeeLeave.getStatus() == null) {
            employeeLeave.setStatus("PENDING");
        }

        return employeeLeaveRepository.save(employeeLeave);
    }

    @Override
    public List<EmployeeLeave> getAllLeaves() {
        return employeeLeaveRepository.findAll();
    }

    @Override
    public List<EmployeeLeave> getLeavesByEmployeeId(Long employeeId) {
        return employeeLeaveRepository.findByEmployeeId(employeeId);
    }

    @Override
    public EmployeeLeave getLeaveById(Long id) {
        return employeeLeaveRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Leave not found with ID: " + id)
                );
    }

    @Override
    public EmployeeLeave updateLeaveStatus(Long id, String status) {

        EmployeeLeave leave = getLeaveById(id);

        leave.setStatus(status);

        return employeeLeaveRepository.save(leave);
    }

    @Override
    public void deleteLeave(Long id) {

        EmployeeLeave leave = getLeaveById(id);

        employeeLeaveRepository.delete(leave);
    }
}
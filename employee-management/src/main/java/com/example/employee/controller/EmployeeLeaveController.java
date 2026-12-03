package com.example.employee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.employee.entity.EmployeeLeave;
import com.example.employee.service.EmployeeLeaveService;

@RestController
@RequestMapping("/api/employee-leaves")
public class EmployeeLeaveController {

    @Autowired
    private EmployeeLeaveService employeeLeaveService;

    @PostMapping
    public ResponseEntity<EmployeeLeave> applyLeave(
            @RequestBody EmployeeLeave employeeLeave) {

        return ResponseEntity.ok(
                employeeLeaveService.applyLeave(employeeLeave)
        );
    }

    @GetMapping
    public ResponseEntity<List<EmployeeLeave>> getAllLeaves() {

        return ResponseEntity.ok(
                employeeLeaveService.getAllLeaves()
        );
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<EmployeeLeave>> getLeavesByEmployeeId(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                employeeLeaveService.getLeavesByEmployeeId(employeeId)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeLeave> getLeaveById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                employeeLeaveService.getLeaveById(id)
        );
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<EmployeeLeave> updateLeaveStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return ResponseEntity.ok(
                employeeLeaveService.updateLeaveStatus(id, status)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteLeave(
            @PathVariable Long id) {

        employeeLeaveService.deleteLeave(id);

        return ResponseEntity.ok(
                "Leave deleted successfully"
        );
    }
}
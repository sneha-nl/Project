package com.example.employee.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.employee.entity.Employee;
import com.example.employee.entity.EmployeeLeave;
import com.example.employee.repository.EmployeeLeaveRepository;
import com.example.employee.repository.EmployeeRepository;

import java.time.LocalDate;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(
            EmployeeRepository employeeRepository,
            EmployeeLeaveRepository employeeLeaveRepository) {

        return args -> {

            // Employee 1
            Employee employee = new Employee();

            employee.setName("Sneha");
            employee.setEmail("sneha@gmail.com");
            employee.setPhone("6361730497");
            employee.setDepartment("IT");
            employee.setDesignation("Java Developer");
            employee.setSalary(35000.0);
            employee.setJoiningDate(LocalDate.of(2026, 6, 10));
            employee.setAddress("Bangalore");
            employee.setStatus("ACTIVE");

            Employee savedEmployee = employeeRepository.save(employee);

            // Leave details
            EmployeeLeave leave = new EmployeeLeave();

            leave.setEmployeeId(savedEmployee.getId());
            leave.setLeaveType("Casual Leave");
            leave.setFromDate(LocalDate.of(2026, 12, 10));
            leave.setToDate(LocalDate.of(2026, 12, 12));
            leave.setNumberOfDays(3);
            leave.setReason("Personal work");
            leave.setStatus("PENDING");

            EmployeeLeave savedLeave =
                    employeeLeaveRepository.save(leave);

            // Console output
            System.out.println("=================================");
            System.out.println("EMPLOYEE SAVED SUCCESSFULLY");
            System.out.println("=================================");

            System.out.println("Employee ID   : " + savedEmployee.getId());
            System.out.println("Name          : " + savedEmployee.getName());
            System.out.println("Email         : " + savedEmployee.getEmail());
            System.out.println("Department    : " + savedEmployee.getDepartment());
            System.out.println("Designation   : " + savedEmployee.getDesignation());
            System.out.println("Salary        : " + savedEmployee.getSalary());
            System.out.println("Status        : " + savedEmployee.getStatus());

            System.out.println();
            System.out.println("=================================");
            System.out.println("LEAVE SAVED SUCCESSFULLY");
            System.out.println("=================================");

            System.out.println("Leave ID      : " + savedLeave.getId());
            System.out.println("Employee ID   : " + savedLeave.getEmployeeId());
            System.out.println("Leave Type    : " + savedLeave.getLeaveType());
            System.out.println("From Date     : " + savedLeave.getFromDate());
            System.out.println("To Date       : " + savedLeave.getToDate());
            System.out.println("Days          : " + savedLeave.getNumberOfDays());
            System.out.println("Reason        : " + savedLeave.getReason());
            System.out.println("Status        : " + savedLeave.getStatus());

            System.out.println("=================================");
        };
    }
}
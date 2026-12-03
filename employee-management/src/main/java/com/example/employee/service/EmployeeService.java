package com.example.employee.service;

import java.util.List;

import com.example.employee.entity.Employee;

public interface EmployeeService {

    Employee addEmployee(Employee employee);

    List<Employee> getAllEmployees();

    Employee getEmployeeById(Long id);

    Employee updateEmployee(Long id, Employee employee);

    void deleteEmployee(Long id);

    List<Employee> searchEmployee(String name);

    List<Employee> getEmployeesByDepartment(String department);

    List<Employee> getEmployeesByDesignation(String designation);

    Employee updateLeave(Long id, Integer totalLeave, Integer usedLeave);

    Employee getLeaveDetails(Long id);
}
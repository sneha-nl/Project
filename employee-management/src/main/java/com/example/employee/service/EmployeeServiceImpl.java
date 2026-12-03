
package com.example.employee.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.employee.entity.Employee;
import com.example.employee.exception.EmployeeNotFoundException;
import com.example.employee.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public Employee addEmployee(Employee employee) {

        if (employee.getTotalLeave() == null) {
            employee.setTotalLeave(20);
        }

        if (employee.getUsedLeave() == null) {
            employee.setUsedLeave(0);
        }

        if (employee.getRemainingLeave() == null) {
            employee.setRemainingLeave(
                    employee.getTotalLeave() - employee.getUsedLeave()
            );
        }

        if (employee.getStatus() == null) {
            employee.setStatus("ACTIVE");
        }

        return employeeRepository.save(employee);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeById(Long id) {

        return employeeRepository.findById(id)
                .orElseThrow(() ->
                    new EmployeeNotFoundException(
                        "Employee not found with ID: " + id
                    )
                );
    }

    @Override
    public Employee updateEmployee(Long id, Employee employee) {

        Employee existingEmployee = getEmployeeById(id);

        existingEmployee.setName(employee.getName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setPhone(employee.getPhone());
        existingEmployee.setDepartment(employee.getDepartment());
        existingEmployee.setDesignation(employee.getDesignation());
        existingEmployee.setSalary(employee.getSalary());
        existingEmployee.setJoiningDate(employee.getJoiningDate());
        existingEmployee.setAddress(employee.getAddress());
        existingEmployee.setStatus(employee.getStatus());

        return employeeRepository.save(existingEmployee);
    }

    @Override
    public void deleteEmployee(Long id) {

        Employee employee = getEmployeeById(id);

        employeeRepository.delete(employee);
    }

    @Override
    public List<Employee> searchEmployee(String name) {
        return employeeRepository.findByNameContainingIgnoreCase(name);
    }

    @Override
    public List<Employee> getEmployeesByDepartment(String department) {
        return employeeRepository.findByDepartmentIgnoreCase(department);
    }

    @Override
    public List<Employee> getEmployeesByDesignation(String designation) {
        return employeeRepository.findByDesignationIgnoreCase(designation);
    }

    @Override
    public Employee updateLeave(
            Long id,
            Integer totalLeave,
            Integer usedLeave) {

        Employee employee = getEmployeeById(id);

        employee.setTotalLeave(totalLeave);
        employee.setUsedLeave(usedLeave);

        int remainingLeave = totalLeave - usedLeave;

        employee.setRemainingLeave(remainingLeave);

        return employeeRepository.save(employee);
    }

    @Override
    public Employee getLeaveDetails(Long id) {
        return getEmployeeById(id);
    }
}

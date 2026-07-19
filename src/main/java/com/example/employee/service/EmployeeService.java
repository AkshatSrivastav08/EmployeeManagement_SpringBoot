package com.example.employee.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.employee.dao.EmployeeDao;
import com.example.employee.models.Employee;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeDao dao;

    public String addEmployee(Employee employeeDetails) {
        return dao.addEmployee(employeeDetails);
    }

    public String updateName(Integer empId, String name) {
        return dao.updateName(empId, name);
    }

    public Employee getEmployeeByID(Integer empId) {
        return dao.getEmployeeByID(empId);
    }

    // Get all employees
    public List<Employee> getEmployees() {
        return dao.getEmployees();
    }

    // Delete employee by ID
    public String deleteEmployee(Integer empId) {
        return dao.deleteEmployee(empId);
    }
}
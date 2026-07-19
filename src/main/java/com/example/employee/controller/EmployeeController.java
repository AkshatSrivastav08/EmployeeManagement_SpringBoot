package com.example.employee.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.employee.models.Employee;
import com.example.employee.service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @GetMapping("/get-name")
    public String getName() {
        return "Akshat";
    }

    @PostMapping("/add-employee")
    public String addEmployee(@RequestBody Employee employeeDetails) {
        return service.addEmployee(employeeDetails);
    }

    @PutMapping("/update-name/{id}")
    public String updateName(
            @PathVariable("id") Integer empId,
            @RequestHeader("newName") String name) {

        return service.updateName(empId, name);
    }

    @GetMapping("/getEmployeeById/{id}")
    public Employee getEmployeeById(@PathVariable("id") Integer empId) {
        return service.getEmployeeByID(empId);
    }

    // Get all employees
    @GetMapping("/getEmployees")
    public List<Employee> getEmployees() {
        return service.getEmployees();
    }

    // Delete employee by ID
    @DeleteMapping("/deleteEmployee/{id}")
    public String deleteEmployee(@PathVariable("id") Integer empId) {
        return service.deleteEmployee(empId);
    }
}
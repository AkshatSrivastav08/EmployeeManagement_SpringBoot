package com.example.employee.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.employee.models.Employee;

@Repository
public class EmployeeDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public String addEmployee(Employee emp) {

        String query = "INSERT INTO employee2(empCode, empName, salary, deptCode, commission) VALUES (?, ?, ?, ?, ?)";

        int status = jdbcTemplate.update(
                query,
                emp.getEmpCode(),
                emp.getEmpName(),
                emp.getSalary(),
                emp.getDeptCode(),
                emp.getCommission());

        if (status == 1)
            return "Employee Added Successfully " + emp.getEmpCode();
        else
            return "Adding employee failed";
    }

    public String updateName(Integer empId, String name) {

        String query = "UPDATE employee2 SET empName=? WHERE empCode=?";

        int status = jdbcTemplate.update(query, name, empId);

        if (status == 1)
            return "Employee name updated with ID: " + empId + " to " + name;
        else
            return "Updating employee failed";
    }

    public Employee getEmployeeByID(Integer empId) {

        String query = "SELECT * FROM employee2 WHERE empCode=?";

        return jdbcTemplate.queryForObject(
                query,
                new BeanPropertyRowMapper<>(Employee.class),
                empId);
    }

    // Get all employees
    public List<Employee> getEmployees() {

        String query = "SELECT * FROM employee2";

        return jdbcTemplate.query(
                query,
                new BeanPropertyRowMapper<>(Employee.class));
    }

    // Delete employee by ID
    public String deleteEmployee(Integer empId) {

        String query = "DELETE FROM employee2 WHERE empCode=?";

        int status = jdbcTemplate.update(query, empId);

        if (status == 1)
            return "Employee deleted successfully with ID: " + empId;
        else
            return "Employee not found with ID: " + empId;
    }
}
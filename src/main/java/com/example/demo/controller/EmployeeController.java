package com.example.demo.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Employee;
import com.example.demo.repository.EmployeeRepository;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    // POST - save employee
    @PostMapping("/post")
    public Employee saveEmployee(@RequestBody Employee employee) {
        return employeeRepository.save(employee);
    }

    // GET - test endpoint
    @GetMapping("/test")
    public String test() {
        return "Employee API is working";
    }

    // GET - all employees
    @GetMapping("/map")
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
}

package com.company.teamperformance.controller;

import com.company.teamperformance.model.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class EmployeeController {

    @GetMapping("/employees")
    public List<Employee> getEmployees() {

        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee(1, "John", "Developer", 5));
        employees.add(new Employee(2, "Arun", "Tester", 3));
        employees.add(new Employee(3, "Priya", "Manager", 7));

        return employees;
    }
}

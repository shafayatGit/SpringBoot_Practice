package com.classwork.demo.controllers;

import com.classwork.demo.models.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class EmployeeController {

    // Store all employees
    List<Employee> employees = new ArrayList<>();

    // Show Employee Form
    @GetMapping("/employee")
    public String showEmployeeForm() {
        return "employee";
    }

    // Submit Employee
    @PostMapping("/saveEmployee")
    public String saveEmployee(
            @RequestParam("name") String name,
            @RequestParam("id") int id,
            @RequestParam("salary") double salary,
            Model model) {

        Employee employee = new Employee(name, id, salary);

        employees.add(employee);

        boolean bonusEligible = salary > 50000;

        model.addAttribute("employee", employee);
        model.addAttribute("bonusEligible", bonusEligible);

        return "employeeResult";
    }

    // Show All Employees
    @GetMapping("/allEmployees")
    public String showAllEmployees(Model model) {

        model.addAttribute("employees", employees);

        return "employeeList";
    }
}
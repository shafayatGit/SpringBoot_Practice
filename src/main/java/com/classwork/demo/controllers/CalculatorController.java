package com.classwork.demo.controllers;

import com.classwork.demo.models.Calculator;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalculatorController {

    // Show Calculator Form
    @GetMapping("/calculator")
    public String showCalculator() {
        return "calculator";
    }

    // Calculate Result
    @PostMapping("/calculate")
    public String calculate(
            @RequestParam("num1") double num1,
            @RequestParam("num2") double num2,
            @RequestParam("operation") String operation,
            Model model) {

        double result = 0;

        if (operation.equals("add")) {
            result = num1 + num2;
        }
        else if (operation.equals("subtract")) {
            result = num1 - num2;
        }
        else if (operation.equals("multiply")) {
            result = num1 * num2;
        }
        else if (operation.equals("divide")) {
            if (num2 == 0) {
                model.addAttribute("error", "Cannot divide by zero!");
                return "calculatorResult";
            }
            result = num1 / num2;
        }

        Calculator calculator = new Calculator(
                num1, num2, operation, result
        );

        model.addAttribute("calculator", calculator);

        return "calculatorResult";
    }
}
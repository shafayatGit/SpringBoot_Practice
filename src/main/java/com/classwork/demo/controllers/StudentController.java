package com.classwork.demo.controllers;

import com.classwork.demo.models.Student;
import com.classwork.demo.service.LogService;
import com.classwork.demo.service.StudentFileService;
import com.classwork.demo.service.UniversityService;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.classwork.demo.service.StudentService;

import java.time.Clock;

@Controller // This is a bean a java object that spring instantiates, configures and manages
public class StudentController {

//    private final StudentService studentService;
//    private final UniversityService universityService;
//    private final String appGreeting;
//    private final Clock systemClock;
//    private final LogService logService;
//    private final StudentFileService studentFileService;

    // Dependency Injection
//    public StudentController(StudentService studentService, UniversityService universityService, String appGreeting, Clock systemClock, LogService logService, StudentFileService studentFileService){
//        this.studentService = studentService;
//        this.universityService=universityService;
//        this.appGreeting = appGreeting;
//        this.systemClock = systemClock;
//        this.logService = logService;
//        this.studentFileService = studentFileService;
//    }

    @GetMapping("/")//Read data from browser request
    public String login(){

        return "login";//templates/login.html

    }

//    @GetMapping("/index")
//    public String home(Model model) {
//        model.addAttribute("greeting", appGreeting);
//        model.addAttribute("serverTime", java.time.LocalDateTime.now(systemClock));
//        return "index";
//    }
//
//    @GetMapping("/students")
//    public String students(Model model) {
//        model.addAttribute("students", studentFileService.loadStudents());
//        model.addAttribute("logs",logService.viewLog());
//        return "students";
//    }
//
//
//    @PostMapping("/submit")//creates data for browser request
//    public String submitStudent(
//            @RequestParam String name,//Reads the parameter "name"
//            @RequestParam int id,
//            @RequestParam double cgpa,
//            Model model){//model takes the params and create output object for request
//
//        Student student = new Student(name,id,cgpa);
//
//        // Save student to file
//        studentFileService.saveStudent(student);
//
//        // Write to log
//        logService.log("Student submitted: " + student.getName()
//                + ", ID: " + student.getId());
//
//        String grade = studentService.calculateGrade(cgpa);
//        String uni = universityService.getName();
//        model.addAttribute("student",student);
//        model.addAttribute("grade",grade);
//        model.addAttribute("university",uni);
//
//
//        return "result";//templates/result.html
//
//    }


}


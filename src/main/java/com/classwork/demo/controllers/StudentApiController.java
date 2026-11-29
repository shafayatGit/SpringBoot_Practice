package com.classwork.demo.controllers;

import com.classwork.demo.models.Student;
import com.classwork.demo.service.StudentFileService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentApiController {

    private final StudentFileService studentFileService;

    public StudentApiController(StudentFileService studentFileService) {
        this.studentFileService = studentFileService;
    }

    // GET /api/students  -> returns JSON array of all saved students
    @GetMapping
    public List<Student> getAllStudents() {
        return studentFileService.loadStudents();
    }

    // GET /api/students/2  -> @PathVariable pulls "2" out of the URL itself
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable int id) {
        return studentFileService.loadStudents().stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/students with a JSON body -> @RequestBody converts JSON into a Student
    @PostMapping
    public ResponseEntity<Student> addStudent(@RequestBody Student student) {
        studentFileService.saveStudent(student);
        return ResponseEntity.ok(student);
    }

    @GetMapping("/minCgpa")
    public List<Student> filterByMinCgpa(
            @RequestParam(defaultValue = "0.0") double minCgpa) {
        return studentFileService.loadStudents().stream()
                .filter(s -> s.getCgpa() >= minCgpa)
                .toList();
    }
}
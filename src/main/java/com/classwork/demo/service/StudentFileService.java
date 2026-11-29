package com.classwork.demo.service;

import com.classwork.demo.models.Student;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentFileService {

    private static final String FILE_NAME = "students.dat";

    // SERIALIZATION: object -> bytes -> disk
    public void saveStudent(Student student) {
        List<Student> students = loadStudents();
        students.add(student);

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(students);
            System.out.println("Saved student to file: " + student.getName());
        } catch (IOException e) {
            System.out.println("Error saving student: " + e.getMessage());
        }
    }

    // DESERIALIZATION: bytes on disk -> object back in memory
    @SuppressWarnings("unchecked")
    public List<Student> loadStudents() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Student>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading students: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}

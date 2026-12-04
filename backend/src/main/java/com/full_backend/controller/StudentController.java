package com.full_backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.full_backend.repository.StudentRepository;
import com.full_backend.entity.Student;

@RestController
public class StudentController {

    StudentRepository repo;

    StudentController(StudentRepository repo) {
        this.repo = repo;
    }



    @PostMapping("/api/addStudent")
    public String addStudent(@RequestBody String student) {
        repo.save(new Student(student));
        return "Student Added!";
    }

    @GetMapping("/api/students")
    public List<Student> getStudents() {
        return repo.findAll();
    }

    /*@PostMapping("/addStudent")
    public String StudentAdded(@RequestBody Student student) {
        repo.save(student);
        return "Student Added!";
    }*/

}

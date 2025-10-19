package com.yuustu.project_web.backend.controller;

import com.yuustu.project_web.backend.model.Student;
import com.yuustu.project_web.backend.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class StudentController {
    @Autowired
    private StudentService studentService;
    @PostMapping("/create")
    public ResponseEntity<?> createStudent(
            @RequestBody Student newStudent
            ) {
        if(newStudent == null) {
            return ResponseEntity.badRequest().body("Invalid student data");
        }
        studentService.createStudent(newStudent);
        return ResponseEntity.ok("Student created successfully");
    }
    @PostMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(
            @PathVariable String id
    ) {
        if(id == null || id.isEmpty()) {
            return ResponseEntity.badRequest().body("Invalid student ID");
        }
        studentService.deleteStudent(id);
        return ResponseEntity.ok("Student deleted successfully");
    }
    @GetMapping("/list")
    public ResponseEntity<?> listStudents() {
        return ResponseEntity.ok(studentService.listStudents());
    }
}

package com.yuustu.project_web.backend.services;

import com.yuustu.project_web.backend.model.Student;
import com.yuustu.project_web.backend.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class StudentService {
    @Autowired

    private StudentRepository studentRepository;

    public void createStudent(Student student) {
        studentRepository.insert(student);
    }
    public void deleteStudent(String id) {
        studentRepository.deleteById(id);
    }
    public List<Student> listStudents() {
        return studentRepository.findAll();
    }
}

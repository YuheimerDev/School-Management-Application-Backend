package com.yuustu.project_web.backend.repository;

import com.yuustu.project_web.backend.model.Student;
import org.springframework.data.mongodb.repository.MongoRepository;


public interface StudentRepository extends MongoRepository<Student, String> {

}

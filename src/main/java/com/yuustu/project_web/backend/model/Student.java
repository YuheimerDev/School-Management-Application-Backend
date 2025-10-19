package com.yuustu.project_web.backend.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "students")
@Data
public class Student {
    @Id
    private String id;
    private String firstName;
    private String lastName;
    private int age;
    private String teacher;
}

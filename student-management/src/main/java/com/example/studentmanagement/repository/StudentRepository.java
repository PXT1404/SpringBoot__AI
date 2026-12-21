package com.example.studentmanagement.repository;

import com.example.studentmanagement.entity.Student;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepository {

    public List<Student> findAll() {
        return List.of(
                new Student(1L, "Nguyen Van A", "a@gmail.com"),
                new Student(2L, "Nguyen Van B", "b@gmail.com")
        );
    }
}
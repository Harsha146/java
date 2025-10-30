package com.in60minutes.service;

import com.in60minutes.entity.Student;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentService {
    Student getById(Long id);

    void saveStudent(Student student);

    List<Student> getAll();
}

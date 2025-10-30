package com.in60minutes.service.impl;

import com.in60minutes.entity.Student;
import com.in60minutes.repository.StudentRepo;
import com.in60minutes.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    StudentRepo studentRepo;

    @Override
    public Student getById(Long id) {
        return studentRepo.findById(id).get();
    }

    @Override
    public void saveStudent(Student student) {
        studentRepo.save(student);
    }

    @Override
    public List<Student> getAll() {
        List<Student> students = studentRepo.findAll();
        return students;
    }
}

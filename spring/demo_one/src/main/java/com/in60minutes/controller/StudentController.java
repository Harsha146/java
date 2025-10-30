package com.in60minutes.controller;

import com.in60minutes.entity.Student;
import com.in60minutes.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentController {

    @Autowired
    StudentService studentService;

    @PostMapping("/save")
    public Student saveStudent(@RequestBody Student student) {
        studentService.saveStudent(student);
        return student;
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable Long id){
        return studentService.getById(id);
    }

    @GetMapping("/all")
    public List<Student> getAllStudents(){
        return studentService.getAll();
    }
}

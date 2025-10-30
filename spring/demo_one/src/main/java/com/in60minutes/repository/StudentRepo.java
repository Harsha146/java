package com.in60minutes.repository;

import com.in60minutes.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping
public interface StudentRepo extends JpaRepository<Student,Long> {
}

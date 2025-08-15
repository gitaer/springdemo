package com.example.springdemo.repository;

import com.example.springdemo.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    // 正确的方法命名
    List<Student> findByMajor(String major); // 使用属性名 "major"
}
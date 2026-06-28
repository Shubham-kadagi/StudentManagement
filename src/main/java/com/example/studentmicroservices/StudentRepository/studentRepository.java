package com.example.studentmicroservices.StudentRepository;

import com.example.studentmicroservices.StudentEntity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface studentRepository extends JpaRepository<Student, Integer> {

}

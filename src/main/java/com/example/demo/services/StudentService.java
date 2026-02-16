package com.example.demo.services;

import com.example.demo.DTO.StudentDTO;
import com.example.demo.entity.Student;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;


public interface StudentService {
    Optional<StudentDTO> getStudentById(@PathVariable long id);
    List<StudentDTO> getAllStudents();
    ResponseEntity<StudentDTO> addStudent(@RequestBody Student student);
    ResponseEntity<String> deleteStudentById(@PathVariable long id);
}

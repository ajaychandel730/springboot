package com.example.demo.controller;

import com.example.demo.DTO.StudentDTO;
import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import com.example.demo.services.implement.StudentServiceImple;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class StudentController {
    private final StudentServiceImple studentService;

    @GetMapping("/student/{id}")
    public Optional<StudentDTO> getStudentById(@PathVariable long id){
      return studentService.getStudentById(id);
    }
    @GetMapping("/students")
    public List<StudentDTO> getAllStudents(){
       return studentService.getAllStudents();
    }

    @PostMapping("/add/student")
    public ResponseEntity<StudentDTO> addStudent(@RequestBody Student student){
       return  studentService.addStudent(student);
    }

    @DeleteMapping("/remove/student/{id}")
    public ResponseEntity<String> deleteStudentById(@PathVariable long id){
      return studentService.deleteStudentById(id);

    }

}

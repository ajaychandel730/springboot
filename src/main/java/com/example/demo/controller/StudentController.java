package com.example.demo.controller;

import com.example.demo.DTO.StudentDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @GetMapping
    public StudentDTO getStudent(){
        return new StudentDTO(1, "ajay", "street-002");
    }

}

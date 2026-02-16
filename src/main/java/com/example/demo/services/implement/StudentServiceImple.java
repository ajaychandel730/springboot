package com.example.demo.services.implement;

import com.example.demo.DTO.StudentDTO;
import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import com.example.demo.services.StudentService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.antlr.v4.runtime.tree.pattern.ParseTreePattern;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class StudentServiceImple implements StudentService {
    private final StudentRepository studentRepository;

    @Override
    public Optional<StudentDTO> getStudentById(long id) {
        Optional<Student> student = studentRepository.findById(id);
        if(student.isPresent()){
            Student s1 = student.get();
            StudentDTO studentDTO = new StudentDTO(s1.getId(), s1.getName() , s1.getAddress());
            return Optional.of(studentDTO);
        }else{
            return Optional.empty();
        }
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students.stream().map(student-> new StudentDTO(student.getId(), student.getName(), student.getAddress())).toList();
    }

    @Override
    public ResponseEntity<StudentDTO> addStudent(Student student) {
        Student newStudent =  studentRepository.save(student);
        StudentDTO studentDto = new StudentDTO(newStudent.getId(), newStudent.getName(), newStudent.getAddress());
        return ResponseEntity.status(HttpStatus.CREATED).body(studentDto);
    }

    @Override
    public ResponseEntity<String> deleteStudentById(long id) {
        Optional<Student> student = studentRepository.findById(id);
        if(student.isPresent()){
            studentRepository.deleteById(id);
            return ResponseEntity.status(HttpStatus.OK).body("student is deleted on id:"+id);
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student on id:"+id + " not found.");
        }
    }
}

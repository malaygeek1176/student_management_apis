package com.example.studentapi.controller;


import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import com.example.studentapi.model.Student;
import com.example.studentapi.service.StudentService;

import java.util.List;


@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService=studentService;
    }

    //create student
    @PostMapping
    public ResponseEntity<?> createStudent(@Valid @RequestBody Student student){

        Student savedStudent = studentService.createStudent(student);

        if(savedStudent == null){
            return ResponseEntity.status(HttpStatus.CONFLICT).body("student with this email already exists!");
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(savedStudent);
    }

    //get all student
    @GetMapping
    public List<Student> getAllStudents(){
        return studentService.getAllStudents();
    }

    //get student by id

    @GetMapping("{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id){
        Student student = studentService.getStudentById(id);

        if(student == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(student);
    }

    //update student
    @PutMapping("{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @Valid @RequestBody Student student){
        Student updateStudent = studentService.updateStudent(id, student);

        if(updateStudent == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updateStudent);
    }

    //delete student
    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        boolean deleted = studentService.deleteStudent(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    //partial updation
    @PatchMapping("{id}")
    public ResponseEntity<Student> partialUpdateStudent(@PathVariable Long id, @RequestBody Student student){
        Student partialUpdateStudent = studentService.partialUpdateStudent(id, student);

        if(partialUpdateStudent == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(partialUpdateStudent);
    }
}


package com.example.studentapi.service;

import com.example.studentapi.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
public class StudentService {

    private final List<Student> students = new ArrayList<>();

    private Long nextId = 1L;

    private static final Set<String> ALLOWED_SUBJECTS = Set.of("Java","Python","C++","Database Management System","Web Development");

    public boolean isValidSubject(String course){

        return course != null &&
                ALLOWED_SUBJECTS.stream()
                        .anyMatch(subject -> subject.equalsIgnoreCase(course.trim()));
    }

    // Create Student
    public Student createStudent(Student student) {

        //check whether email already exists
        boolean emailExists = students.stream() //stream check existing records
                        .anyMatch(s -> //anyMatch checks whether the email already exists.
                            s.getEmail() != null &&
                            student.getEmail() != null &&
                            s.getEmail().equalsIgnoreCase(student.getEmail().trim()
                            )
                        );
        //prevent duplicate student
        if(emailExists){
            return null;
        }
        student.setId(nextId++);
        students.add(student);
        return student;
    }

    // Get All Students
    public List<Student> getAllStudents() {

        return students;
    }

    // Get Student By ID
    public Student getStudentById(Long id) {

        return students.stream()
                .filter(student -> student.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // Update Student
    public Student updateStudent(Long id, Student updatedStudent) {

        Student student = getStudentById(id);

        if (student != null) {

            student.setName(updatedStudent.getName());
            student.setEmail(updatedStudent.getEmail());
            student.setCourse(updatedStudent.getCourse());
        }

        return student;
    }

    // Delete Student
    public boolean deleteStudent(Long id) {

        return students.removeIf(
                student -> student.getId().equals(id)
        );
    }

    public Student partialUpdateStudent(Long id, Student partialUpdateStudent) {

        Student student = getStudentById(id);

        if(student != null){
            student.setName(partialUpdateStudent.getName());
            student.setEmail(partialUpdateStudent.getEmail());
            student.setCourse(partialUpdateStudent.getCourse());
        }

        return student;
    }
}

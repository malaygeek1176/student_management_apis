package com.example.studentapi.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Student {
    private Long id;

    @NotBlank(message = "Name connot be empty")
    private String name;

    @NotBlank(message = "Email connot be empty")
    @Email(message = "Please enter a valid email address")
    private String email;

    @NotBlank(message = "Course connot be empty")
    private String course;


    public Student(Long id, String name, String email, String course) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
    }


}

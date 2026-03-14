package com.klu.skill9.controller;

import com.klu.skill9.model.Student;
import com.klu.skill9.exception.StudentNotFoundException;
import com.klu.skill9.exception.InvalidInputException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable String id) {

        int studentId;

        try {
            studentId = Integer.parseInt(id);
        } 
        catch (NumberFormatException e) {
            throw new InvalidInputException("Student ID must be a number");
        }

        if(studentId != 1){
            throw new StudentNotFoundException("Student with ID " + studentId + " not found");
        }

        return new Student(1,"Preet","Computer Science");
    }

}
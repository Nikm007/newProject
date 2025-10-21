package com.springboot.practise.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.practise.dto.StudentDto;
import com.springboot.practise.service.StudentService;

import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor
public class StudentController {

    
    private final StudentService studentService;

    
    
    @GetMapping("/student")
    public StudentDto getStudent() {
        return new StudentDto("John Doe", 1L, "OK");
    }
    @GetMapping("/students")
    public List<StudentDto> getAllStudent1() {
        return studentService.getAllStudents();

}

    @GetMapping("/students/debug")
    public List<StudentDto> getStudentsDebug() {
        return java.util.List.of(
            new StudentDto("Alice", 11L, "a@example.com"),
            new StudentDto("Bob", 12L, "b@example.com")
        );
    }


    
    
}




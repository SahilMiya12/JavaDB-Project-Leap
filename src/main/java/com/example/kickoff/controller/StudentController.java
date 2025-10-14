package com.example.kickoff.controller;


import com.example.kickoff.service.StudentService;
import com.example.kickoff.entity.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    //cretae resource
    public Student addStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }
  @GetMapping("/classname")
    public String getClassName() {
    
        return studentService.getClass().getName();
    }  
}

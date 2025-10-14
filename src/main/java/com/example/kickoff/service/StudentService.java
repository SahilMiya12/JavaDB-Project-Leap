package com.example.kickoff.service;

import org.springframework.stereotype.Service;
import com.example.kickoff.repository.StudentRepository;
import com.example.kickoff.entity.Student;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }
}

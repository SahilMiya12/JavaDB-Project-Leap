package com.example.kickoff.service;

import org.springframework.stereotype.Service;
import com.example.kickoff.repository.StudentRepository;
import com.example.kickoff.entity.Student;
import java.util.List;
import java.util.Optional;


@Service
public class StudentService {
    private final StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    //CREATE
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }
    //READ
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
}
public List<Student> getStudentsByName(String name) {
        return studentRepository.findByName(name);
    }
    //UPDATE
    public Student updateStudent(Long id, Student updatedStudent) {
        return studentRepository.findById(id)
            .map(student -> {
                student.setName(updatedStudent.getName());
                student.setAge(updatedStudent.getAge());
                student.setEmail(updatedStudent.getEmail());
                return studentRepository.save(student);
            })
            .orElseThrow(() -> new RuntimeException("Student not found with id " + id));
    }
    //PARTIAL UPDATE
    public Student partialUpdateStudent(Long id, Student partialStudent) {
        return studentRepository.findById(id)
            .map(student -> {
                if (partialStudent.getName() != null) {
                    student.setName(partialStudent.getName());
                }
                if (partialStudent.getAge() != 0) { // Assuming age 0 is not valid
                    student.setAge(partialStudent.getAge());
                }
                if (partialStudent.getEmail() != null) {
                    student.setEmail(partialStudent.getEmail());
                }
                return studentRepository.save(student);
            })
            .orElseThrow(() -> new RuntimeException("Student not found with id " + id));
    }
    //DELETE
    public void deleteStudent(Long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
        } else {
            throw new RuntimeException("Student not found with id " + id);
        }
      
    }
}
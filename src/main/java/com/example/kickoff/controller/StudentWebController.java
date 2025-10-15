package com.example.kickoff.controller;

import com.example.kickoff.entity.Student;
import com.example.kickoff.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/web/students")  // Changed from "/students" to "/web/students"
public class StudentWebController {

    private final StudentService studentService;

    public StudentWebController(StudentService studentService) {
        this.studentService = studentService;
    }

    // 1️⃣ Display all students (HTML page)
    @GetMapping
    public String listStudents(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        return "students"; // Thymeleaf template: students.html
    }

    // 2️⃣ Show form to add new student
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        return "student-add"; // Thymeleaf template: student-add.html
    }

    // 3️⃣ Handle saving new student
    @PostMapping("/save")
    public String saveStudent(@ModelAttribute("student") Student student) {
        studentService.saveStudent(student);
        return "redirect:/web/students";  // Updated redirect
    }

    // 4️⃣ Show form to edit student
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Student student = studentService.getStudentById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id " + id));
        model.addAttribute("student", student);
        return "student-edit"; // Thymeleaf template: student-edit.html
    }

    // 5️⃣ Handle update of student
    @PostMapping("/update/{id}")
    public String updateStudent(@PathVariable Long id, @ModelAttribute("student") Student student) {
        studentService.updateStudent(id, student);
        return "redirect:/web/students";  // Updated redirect
    }

    // 6️⃣ Delete a student
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "redirect:/web/students";  // Updated redirect
    }
}
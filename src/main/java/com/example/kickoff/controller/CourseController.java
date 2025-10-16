package com.example.kickoff.controller;

import com.example.kickoff.entity.Course;
import com.example.kickoff.service.CourseService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // CREATE
    @PostMapping
    public Course addCourse(@RequestBody Course course) {
        return courseService.saveCourse(course);
    }

    // READ
    @GetMapping
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable Long id) {
        return courseService.getCourseById(id)
            .orElseThrow(() -> new RuntimeException("Course not found with id " + id));
    }

    @GetMapping("/name/{name}")
    public List<Course> getCoursesByName(@PathVariable String name) {
        return courseService.getCoursesByName(name);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Course updateCourse(@PathVariable Long id, @RequestBody Course course) {
        return courseService.updateCourse(id, course);
    }

    // PARTIAL UPDATE
    @PatchMapping("/{id}")
    public Course partialUpdateCourse(@PathVariable Long id, @RequestBody Course course) {
        return courseService.partialUpdateCourse(id, course);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return "Course deleted with id: " + id;
    }
}

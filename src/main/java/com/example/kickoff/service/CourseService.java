package com.example.kickoff.service;

import org.springframework.stereotype.Service;
import com.example.kickoff.repository.CourseRepository;
import com.example.kickoff.entity.Course;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    // CREATE
    public Course saveCourse(Course course) {
        return courseRepository.save(course);
    }

    // READ
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Optional<Course> getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    public List<Course> getCoursesByName(String name) {
        return courseRepository.findByName(name);
    }

    // UPDATE
    public Course updateCourse(Long id, Course updatedCourse) {
        return courseRepository.findById(id)
            .map(course -> {
                course.setName(updatedCourse.getName());
                course.setInstructor(updatedCourse.getInstructor());
                course.setDuration(updatedCourse.getDuration());
                return courseRepository.save(course);
            })
            .orElseThrow(() -> new RuntimeException("Course not found with id " + id));
    }

    // PARTIAL UPDATE
    public Course partialUpdateCourse(Long id, Course partialCourse) {
        return courseRepository.findById(id)
            .map(course -> {
                if (partialCourse.getName() != null) course.setName(partialCourse.getName());
                if (partialCourse.getInstructor() != null) course.setInstructor(partialCourse.getInstructor());
                if (partialCourse.getDuration() != 0) course.setDuration(partialCourse.getDuration());
                return courseRepository.save(course);
            })
            .orElseThrow(() -> new RuntimeException("Course not found with id " + id));
    }

    // DELETE
    public void deleteCourse(Long id) {
        if (courseRepository.existsById(id)) {
            courseRepository.deleteById(id);
        } else {
            throw new RuntimeException("Course not found with id " + id);
        }
    }
}

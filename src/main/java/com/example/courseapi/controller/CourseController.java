package com.example.courseapi.controller;

import com.example.courseapi.entity.Course;
import com.example.courseapi.service.CourseService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    // ADD COURSE
    @PostMapping
    public ResponseEntity<Course> addCourse(@RequestBody Course course) {
        Course saved = service.addCourse(course);
        return new ResponseEntity<Course>(saved, HttpStatus.CREATED);
    }

    // GET ALL COURSES
    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {
        return new ResponseEntity<List<Course>>(service.getAllCourses(), HttpStatus.OK);
    }

    // GET COURSE BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Long id) {

        Optional<Course> course = service.getCourseById(id);

        if (course == null) {
            return new ResponseEntity<Course>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<Course>(HttpStatus.OK);
    }

    // UPDATE COURSE
    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(@PathVariable Long id, @RequestBody Course course) {

        Course updated = service.updateCourse(id, course);

        if (updated == null) {
            return new ResponseEntity<Course>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<Course>(updated, HttpStatus.OK);
    }

    // DELETE COURSE
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCourse(@PathVariable Long id) {

        service.deleteCourse(id);

        return new ResponseEntity<String>("Course deleted successfully", HttpStatus.OK);
    }

    // SEARCH COURSE
    @GetMapping("/search/{title}")
    public ResponseEntity<List<Course>> searchCourse(@PathVariable String title) {

        return new ResponseEntity<List<Course>>(HttpStatus.OK);
    }
}
package com.klu.controller;

import com.klu.model.Course;
import com.klu.service.CourseService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> addCourse(@RequestBody Course c) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addCourse(c));
    }

    @GetMapping
    public ResponseEntity<List<Course>> getAll() {
        return ResponseEntity.ok(service.getAllCourses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Optional<Course> c = service.getCourseById(id);
        return c.isPresent() ? ResponseEntity.ok(c.get())
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Not Found");
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Course c) {
        try {
            return ResponseEntity.ok(service.updateCourse(id, c));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Not Found");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        service.deleteCourse(id);
        return ResponseEntity.ok("Deleted");
    }

    @GetMapping("/search/{title}")
    public ResponseEntity<?> search(@PathVariable String title) {
        List<Course> list = service.searchByTitle(title);
        return list.isEmpty() ? ResponseEntity.status(HttpStatus.NOT_FOUND).body("No Data")
                : ResponseEntity.ok(list);
    }
}
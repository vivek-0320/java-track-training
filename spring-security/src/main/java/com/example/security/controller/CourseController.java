package com.example.security.controller;

import com.example.security.model.Course;
import com.example.security.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping()
    public ResponseEntity<?> getCourse() {
        return ResponseEntity.ok(courseService.getCourses());
    }

    @GetMapping("/add")
    public ResponseEntity<?> addCourse() {
        return ResponseEntity.status(HttpStatus.CREATED).body(courseService.addCourse(new Course(4,"C++","Vivek",9000)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        return ResponseEntity.ok(courseService.getById(id));
    }

}

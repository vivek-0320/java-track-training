package com.example.demo.controller;

import com.example.demo.model.Course;
import com.example.demo.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

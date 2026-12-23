package com.example.security.service;

import com.example.security.model.Course;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {
    private List<Course> courses = new ArrayList<>();

    public CourseService() {
        courses.add(new Course(1,"Java","Dev",15000));
        courses.add(new Course(2,"AI","Amar",10000));
        courses.add(new Course(3,".Net","Sam",8000));
    }

    @PreAuthorize("isAuthenticated()")
    public List<Course> getCourses() {
        return courses;
    }

    @PreAuthorize("hasRole('ADMIN')")
    public String addCourse(Course course) {
        courses.add(course);
        return "Success";
    }

    @PreAuthorize("hasAnyRole('ADMIN','STUDENT')")
    public Course getById(int id) {
        for(Course c : courses) if(c.getId() == id) return c;
        return null;
    }
}

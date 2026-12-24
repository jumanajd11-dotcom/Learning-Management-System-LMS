package com.example.Lab7.Controller;

import com.example.Lab7.Api.ApiResponse;
import com.example.Lab7.Model.Course;
import com.example.Lab7.Service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    // method 1: Get all courses
    @GetMapping("/get")
    public ResponseEntity<?> getCourses() {
        return ResponseEntity.status(200).body(courseService.getCourses());
    }

    // method 2: Add a new course
    @PostMapping("/add")
    public ResponseEntity<?> addCourse(@Valid @RequestBody Course course, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        courseService.addCourse(course);
        return ResponseEntity.status(200).body(new ApiResponse("Course added successfully"));
    }

    // method 3: Update a course
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable String id, @Valid @RequestBody Course course, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        if (courseService.updateCourse(id, course)) {
            return ResponseEntity.status(200).body(new ApiResponse("Course updated successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Course not found"));
    }

    // method 4: Delete a course
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable String id) {
        if (courseService.deleteCourse(id)) {
            return ResponseEntity.status(200).body(new ApiResponse("Course deleted successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Course not found"));
    }

    // method 5: Get one course by id
    @GetMapping("/get/{id}")
    public ResponseEntity<?> getCourseById(@PathVariable String id) {
        Course course = courseService.getCourseById(id);
        if (course == null) {
            return ResponseEntity.status(404).body(new ApiResponse("Course not found"));
        }
        return ResponseEntity.status(200).body(course);
    }

    // method 6: Get courses that start between two dates
    @GetMapping("/between/{from}/{to}")
    public ResponseEntity<?> getCoursesBetween(@PathVariable String from, @PathVariable String to) {
        LocalDate start = LocalDate.parse(from);
        LocalDate end = LocalDate.parse(to);
        return ResponseEntity.status(200).body(courseService.getCoursesBetween(start, end));
    }

    // method 7: Switch the course type online or onsite
    @PutMapping("/type/{id}")
    public ResponseEntity<?> switchType(@PathVariable String id) {
        if (courseService.switchType(id)) {
            return ResponseEntity.status(200).body(new ApiResponse("Type changed successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Course not found"));
    }

    // method 8: Get the course price after the discount code
    @GetMapping("/discount/{id}/{code}")
    public ResponseEntity<?> applyDiscountCode(@PathVariable String id, @PathVariable String code) {
        double newPrice = courseService.applyDiscountCode(id, code);
        if (newPrice == -1) {
            return ResponseEntity.status(400).body(new ApiResponse("Course not found or invalid code, choose SAVE10 or SAVE5"));
        }
        return ResponseEntity.status(200).body(newPrice);
    }
}
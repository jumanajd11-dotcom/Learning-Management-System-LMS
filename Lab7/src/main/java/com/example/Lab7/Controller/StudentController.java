package com.example.Lab7.Controller;

import com.example.Lab7.Api.ApiResponse;
import com.example.Lab7.Model.Student;
import com.example.Lab7.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    // method 1: Get all students
    @GetMapping("/get")
    public ResponseEntity<?> getStudents() {
        return ResponseEntity.status(200).body(studentService.getStudents());
    }

    // method 2: Add a new student
    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@Valid @RequestBody Student student, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        studentService.addStudent(student);
        return ResponseEntity.status(200).body(new ApiResponse("Student added successfully"));
    }

    // method 3: Update a student (including attended days)
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable String id, @Valid @RequestBody Student student, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        if (studentService.updateStudent(id, student)) {
            return ResponseEntity.status(200).body(new ApiResponse("Student updated successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Student not found"));
    }

    // method 4: Delete a student
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable String id) {
        if (studentService.deleteStudent(id)) {
            return ResponseEntity.status(200).body(new ApiResponse("Student deleted successfully"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Student not found"));
    }

    // method 5: Get one student by name
    @GetMapping("/get/{name}")
    public ResponseEntity<?> getStudentByName(@PathVariable String name) {
        Student student = studentService.getStudentByName(name);
        if (student == null) {
            return ResponseEntity.status(404).body(new ApiResponse("Student not found"));
        }
        return ResponseEntity.status(200).body(student);
    }

    // method 6: Get the attendance percentage
    @GetMapping("/attendance/{id}")
    public ResponseEntity<?> getAttendance(@PathVariable String id) {
        double percentage = studentService.getAttendance(id);
        if (percentage == -1) {
            return ResponseEntity.status(404).body(new ApiResponse("Student not found"));
        }
        return ResponseEntity.status(200).body(percentage);
    }

    // method 7: Give a certificate if attendance is 95% or more
    @PutMapping("/certificate/{id}")
    public ResponseEntity<?> checkCertificate(@PathVariable String id) {
        if (studentService.checkCertificate(id)) {
            return ResponseEntity.status(200).body(new ApiResponse("Certificate granted"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Certificate not granted"));
    }

    // method 8: Get the names of graduates (students with a certificate)
    @GetMapping("/graduates")
    public ResponseEntity<?> getGraduates() {
        return ResponseEntity.status(200).body(studentService.getGraduates());
    }
}
package com.example.Lab7.Service;

import com.example.Lab7.Model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class StudentService {

    ArrayList<Student> students = new ArrayList<>();

    // method 1: Get all students
    public ArrayList<Student> getStudents() {
        return students;
    }

    // method 2: Add a new student
    public void addStudent(Student student) {
        students.add(student);
    }

    // method 3: Update a student (including attended days)
    public boolean updateStudent(String id, Student student) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)) {
                student.setCertified(students.get(i).isCertified());
                students.set(i, student);
                return true;
            }
        }
        return false;
    }

    // method 4: Delete a student
    public boolean deleteStudent(String id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)) {
                students.remove(i);
                return true;
            }
        }
        return false;
    }

    // method 5: Get one student by name
    public Student getStudentByName(String name) {
        for (Student student : students) {
            if (student.getName().equalsIgnoreCase(name)) {
                return student;
            }
        }
        return null;
    }

    // method 6: Get the attendance percentage
    public double getAttendance(String id) {
        for (Student student : students) {
            if (student.getId().equals(id)) {
                return student.getAttendedDays() * 100.0 / student.getCourseDays();
            }
        }
        return -1;
    }

    // method 7: Give a certificate if attendance is 95% or more
    public boolean checkCertificate(String id) {
        for (Student student : students) {
            if (student.getId().equals(id) && getAttendance(id) >= 95) {
                student.setCertified(true);
                return true;
            }
        }
        return false;
    }

    // method 8: Get the names of graduates (students with a certificate)
    public ArrayList<String> getGraduates() {
        ArrayList<String> names = new ArrayList<>();
        for (Student student : students) {
            if (student.isCertified()) {
                names.add(student.getName());
            }
        }
        return names;
    }
}
package com.example.Lab7.Service;

import com.example.Lab7.Model.Course;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
public class CourseService {

    ArrayList<Course> courses = new ArrayList<>();

    // method 1: Get all courses
    public ArrayList<Course> getCourses() {
        return courses;
    }

    // method 2: Add a new course
    public void addCourse(Course course) {
        courses.add(course);
    }

    // method 3: Update a course
    public boolean updateCourse(String id, Course course) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equals(id)) {
                courses.set(i, course);
                return true;
            }
        }
        return false;
    }

    // method 4: Delete a course
    public boolean deleteCourse(String id) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equals(id)) {
                courses.remove(i);
                return true;
            }
        }
        return false;
    }

    // method 5: Get one course by id
    public Course getCourseById(String id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return course;
            }
        }
        return null;
    }

    // method 6: Get courses that start between two dates
    public ArrayList<Course> getCoursesBetween(LocalDate from, LocalDate to) {
        ArrayList<Course> result = new ArrayList<>();
        for (Course course : courses) {
            if (course.getStartDate().isAfter(from) && course.getStartDate().isBefore(to)) {
                result.add(course);
            }
        }
        return result;
    }

    // method 7: Switch the course type online or onsite
    public boolean switchType(String id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                if (course.getType().equals("online")) {
                    course.setType("onsite");
                } else {
                    course.setType("online");
                }
                return true;
            }
        }
        return false;
    }

    // method 8: Get the course price after the discount code
    public double applyDiscountCode(String id, String code) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                if (code.equals("SAVE10")) {
                    return course.getPrice() * 90 / 100;
                }
                if (code.equals("SAVE5")) {
                    return course.getPrice() * 95 / 100;
                }
            }
        }
        return -1;
    }
}
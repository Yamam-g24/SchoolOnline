package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/**
 * Student class demonstrating:
 * - Encapsulation (private fields, public getters/setters)
 * - Constructor overloading
 * - toString() method
 * - equals() and hashCode() methods
 */
public class Student extends User {
    private int age;
    private double gpa;
    private final List<Course> enrolledCourses = new ArrayList<>();
    
    // Constructor with required fields
    public Student(String studentId, String name, String email, int age) {
        super(studentId, name, email);
        setAge(age);
        this.gpa = 0.0;
    }
    
    // Constructor with all fields
    public Student(String studentId, String name, String email, int age, double gpa) {
        super(studentId, name, email);
        setAge(age);
        this.gpa = gpa;
    }
    
    /**
     * Get the student's ID using the legacy Student-specific accessor.
     */
    public String getStudentId() {
        return getId();
    }
    
    /**
     * Set the student's ID using the legacy Student-specific accessor.
     */
    public void setStudentId(String studentId) {
        setId(studentId);
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 16 && age <= 100) {
            this.age = age;
        } else {
            throw new IllegalArgumentException("Age must be between 16 and 100");
        }
    }
    
    public double getGpa() {
        return gpa;
    }
    
    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        }
    }
    
    // Validate email format
    public boolean isValidEmail() {
        String email = getEmail();
        return email != null && email.contains("@") && email.contains(".")
                && email.endsWith("@school.edu");
    }

    /**
     * Enroll in a course unless a course with the same ID is already enrolled.
     */
    public void enrollInCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
        }
    }

    /**
     * Drop an enrolled course by ID.
     *
     * @return true if a course was removed, false if no matching course was enrolled
     */
    public boolean dropCourse(String courseId) {
        return enrolledCourses.removeIf(course -> Objects.equals(course.getCourseId(), courseId));
    }

    /**
     * Get a copy of the enrolled courses.
     */
    public List<Course> getEnrolledCourses() {
        return new ArrayList<>(enrolledCourses);
    }

    /**
     * Get the sum of the credits for all enrolled courses.
     */
    public int getTotalCredits() {
        return enrolledCourses.stream()
                .mapToInt(Course::getCredits)
                .sum();
    }

    /**
     * Get the student role.
     */
    @Override
    public String getRole() {
        return "Student";
    }

    /**
     * Calculate and store a credit-weighted GPA from the supplied course grades.
     * Grades are case-insensitive; invalid grades or courses throw an exception.
     */
    public void calculateGpa(Map<Course, String> grades) {
        if (grades == null) {
            throw new IllegalArgumentException("Grades cannot be null");
        }
        if (grades.isEmpty()) {
            setGpa(0.0);
            return;
        }

        double qualityPoints = 0.0;
        double totalCredits = 0.0;
        for (Map.Entry<Course, String> entry : grades.entrySet()) {
            Course course = entry.getKey();
            if (course == null) {
                throw new IllegalArgumentException("Course cannot be null");
            }
            if (course.getCredits() <= 0) {
                throw new IllegalArgumentException("Course credits must be greater than zero");
            }

            String grade = entry.getValue();
            if (grade == null) {
                throw new IllegalArgumentException("Grade cannot be null");
            }
            double gradePoints = switch (grade.trim().toUpperCase(Locale.ROOT)) {
                case "A" -> 4.0;
                case "B" -> 3.0;
                case "C" -> 2.0;
                case "D" -> 1.0;
                case "F" -> 0.0;
                default -> throw new IllegalArgumentException("Invalid grade: " + grade);
            };

            qualityPoints += gradePoints * course.getCredits();
            totalCredits += course.getCredits();
        }

        setGpa(qualityPoints / totalCredits);
    }
    
    @Override
    public String toString() {
        return String.format("Student{id='%s', name='%s', email='%s', age=%d, gpa=%.2f}",
                getId(), getName(), getEmail(), age, gpa);
    }
}

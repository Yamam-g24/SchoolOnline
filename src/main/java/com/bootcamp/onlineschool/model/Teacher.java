package com.bootcamp.onlineschool.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents a teacher and the courses they teach.
 */
public class Teacher extends User {
    private String department;
    private final List<Course> coursesTaught = new ArrayList<>();

    public Teacher(String id, String name, String email, String department) {
        super(id, name, email);
        this.department = department;
    }

    /**
     * Get the teacher's department.
     */
    public String getDepartment() {
        return department;
    }

    /**
     * Set the teacher's department.
     */
    public void setDepartment(String department) {
        this.department = department;
    }

    /**
     * Assign a course unless a course with the same ID is already assigned.
     */
    public void assignCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }
        if (!coursesTaught.contains(course)) {
            coursesTaught.add(course);
        }
    }

    /**
     * Remove an assigned course by ID.
     *
     * @return true if a course was removed, false if no matching course was assigned
     */
    public boolean removeCourse(String courseId) {
        return coursesTaught.removeIf(course -> Objects.equals(course.getCourseId(), courseId));
    }

    /**
     * Get a copy of the courses taught by this teacher.
     */
    public List<Course> getCoursesTaught() {
        return new ArrayList<>(coursesTaught);
    }

    /**
     * Get the teacher role.
     */
    @Override
    public String getRole() {
        return "Teacher";
    }
}

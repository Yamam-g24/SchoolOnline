package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Course Class Tests")
public class CourseTest {

    @Test
    @DisplayName("Should create and update course fields")
    public void testCourseGettersAndSetters() {
        Course course = new Course("CS101", "Introduction to Computer Science", 3);

        assertEquals("CS101", course.getCourseId());
        assertEquals("Introduction to Computer Science", course.getName());
        assertEquals(3, course.getCredits());

        course.setCourseId("CS102");
        course.setName("Data Structures");
        course.setCredits(4);

        assertEquals("CS102", course.getCourseId());
        assertEquals("Data Structures", course.getName());
        assertEquals(4, course.getCredits());
    }

    @Test
    @DisplayName("Should include course details in toString")
    public void testToString() {
        Course course = new Course("CS101", "Introduction to Computer Science", 3);

        assertEquals("Course{courseId='CS101', name='Introduction to Computer Science', credits=3}",
                course.toString());
    }

    @Test
    @DisplayName("Should compare courses by ID")
    public void testEqualsAndHashCode() {
        Course course1 = new Course("CS101", "Introduction to Computer Science", 3);
        Course course2 = new Course("CS101", "Different Name", 4);
        Course course3 = new Course("CS102", "Introduction to Computer Science", 3);

        assertEquals(course1, course2);
        assertNotEquals(course1, course3);
        assertEquals(course1.hashCode(), course2.hashCode());
    }
}

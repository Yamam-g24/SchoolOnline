package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Teacher Class Tests")
public class TeacherTest {

    @Test
    @DisplayName("Should inherit common user fields and identify its role")
    public void testTeacherUserInheritance() {
        Teacher teacher = new Teacher("TCH001", "Ada Lovelace", "ada@school.edu", "Computer Science");
        User user = teacher;

        assertEquals("Teacher", user.getRole());
        assertEquals("TCH001", user.getId());
        assertEquals("Ada Lovelace", user.getName());
        assertEquals("ada@school.edu", user.getEmail());
        assertTrue(user.toString().startsWith("Teacher{"));

        user.setEmail("ada.lovelace@school.edu");
        assertEquals("ada.lovelace@school.edu", teacher.getEmail());

        teacher.setDepartment("Mathematics");
        assertEquals("Mathematics", teacher.getDepartment());
    }

    @Test
    @DisplayName("Should assign and remove courses")
    public void testCourseAssignments() {
        Teacher teacher = new Teacher("TCH001", "Ada Lovelace", "ada@school.edu", "Computer Science");
        Course course1 = new Course("CS101", "Introduction to Computer Science", 3);
        Course course2 = new Course("MATH101", "Calculus I", 4);

        teacher.assignCourse(course1);
        teacher.assignCourse(course2);
        teacher.assignCourse(new Course("CS101", "Duplicate course", 1));

        assertEquals(List.of(course1, course2), teacher.getCoursesTaught());
        assertTrue(teacher.removeCourse("CS101"));
        assertEquals(List.of(course2), teacher.getCoursesTaught());
        assertFalse(teacher.removeCourse("UNKNOWN"));
    }

    @Test
    @DisplayName("Should reject assigning a null course")
    public void testAssignNullCourse() {
        Teacher teacher = new Teacher("TCH001", "Ada Lovelace", "ada@school.edu", "Computer Science");

        assertThrows(IllegalArgumentException.class, () -> teacher.assignCourse(null));
    }
}

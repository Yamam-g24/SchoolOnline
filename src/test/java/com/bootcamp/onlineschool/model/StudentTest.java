package com.bootcamp.onlineschool.model;

import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit tests for Student class
 * Demonstrates:
 * - Test setup with @BeforeEach
 * - Assertions (assertEquals, assertTrue, assertThrows, etc.)
 * - Test naming conventions
 * - Test organization
 */
@DisplayName("Student Class Tests")
public class StudentTest {
    
    private Student student;
    
    @BeforeEach
    public void setUp() {
        student = new Student("STU001", "John Doe", "john@school.edu", 20);
    }
    
    @Test
    @DisplayName("Should create student with valid data")
    public void testStudentCreation() {
        assertNotNull(student);
        assertEquals("STU001", student.getStudentId());
        assertEquals("John Doe", student.getName());
        assertEquals("john@school.edu", student.getEmail());
        assertEquals(20, student.getAge());
        assertEquals(0.0, student.getGpa());
    }

    @Test
    @DisplayName("Should expose student behavior through the User base class")
    public void testStudentUserInheritance() {
        User user = student;

        assertEquals("Student", user.getRole());
        assertEquals("STU001", user.getId());
        assertEquals("John Doe", user.getName());
        assertEquals("john@school.edu", user.getEmail());

        user.setName("Jane Doe");
        assertEquals("Jane Doe", student.getName());
    }
    
    @Test
    @DisplayName("Should validate email format")
    public void testEmailValidation() {
        assertTrue(student.isValidEmail());
        
        student.setEmail("student@school.edu");
        assertTrue(student.isValidEmail());

        student.setEmail("john.doe@school.edu");
        assertTrue(student.isValidEmail());

        student.setEmail("student@gmail.com");
        assertFalse(student.isValidEmail());

        student.setEmail("student@school.com");
        assertFalse(student.isValidEmail());

        student.setEmail("invalid");
        assertFalse(student.isValidEmail());
    }

    @Test
    @DisplayName("Should accept ages at the valid boundaries and between them")
    public void testValidAgeValues() {
        assertEquals(16, new Student("STU002", "Jane Doe", "jane@school.edu", 16).getAge());
        assertEquals(50, new Student("STU003", "Alex Doe", "alex@school.edu", 50).getAge());
        assertEquals(100, new Student("STU004", "Sam Doe", "sam@school.edu", 100).getAge());
    }

    @Test
    @DisplayName("Should reject ages outside the valid range in constructors")
    public void testInvalidAgeInConstructor() {
        assertThrows(IllegalArgumentException.class,
                () -> new Student("STU002", "Jane Doe", "jane@school.edu", 15));
        assertThrows(IllegalArgumentException.class,
                () -> new Student("STU003", "Alex Doe", "alex@school.edu", 101, 3.0));
        assertThrows(IllegalArgumentException.class,
                () -> new Student("STU004", "Sam Doe", "sam@school.edu", -5));
    }

    @Test
    @DisplayName("Should update age through setter and reject invalid updates")
    public void testAgeSetterGetter() {
        student.setAge(50);
        assertEquals(50, student.getAge());

        assertThrows(IllegalArgumentException.class, () -> student.setAge(15));
        assertThrows(IllegalArgumentException.class, () -> student.setAge(101));
        assertThrows(IllegalArgumentException.class, () -> student.setAge(-5));
    }

    @Test
    @DisplayName("Should enroll in courses and calculate total credits")
    public void testEnrollInCourseAndTotalCredits() {
        Course course1 = new Course("CS101", "Introduction to Computer Science", 3);
        Course course2 = new Course("MATH101", "Calculus I", 4);

        student.enrollInCourse(course1);
        student.enrollInCourse(course2);

        assertEquals(2, student.getEnrolledCourses().size());
        assertEquals(7, student.getTotalCredits());
    }

    @Test
    @DisplayName("Should prevent enrolling in the same course twice")
    public void testDuplicateCourseEnrollment() {
        Course course = new Course("CS101", "Introduction to Computer Science", 3);
        student.enrollInCourse(course);
        student.enrollInCourse(new Course("CS101", "Different Name", 4));

        assertEquals(1, student.getEnrolledCourses().size());
        assertEquals(3, student.getTotalCredits());
    }

    @Test
    @DisplayName("Should drop an enrolled course by ID")
    public void testDropCourse() {
        student.enrollInCourse(new Course("CS101", "Introduction to Computer Science", 3));
        student.enrollInCourse(new Course("MATH101", "Calculus I", 4));

        assertTrue(student.dropCourse("CS101"));
        assertEquals(1, student.getEnrolledCourses().size());
        assertEquals(4, student.getTotalCredits());
    }

    @Test
    @DisplayName("Should leave enrollments unchanged when dropping a non-existent course")
    public void testDropNonExistentCourse() {
        student.enrollInCourse(new Course("CS101", "Introduction to Computer Science", 3));

        assertFalse(student.dropCourse("UNKNOWN"));
        assertEquals(1, student.getEnrolledCourses().size());
        assertEquals(3, student.getTotalCredits());
    }

    @Test
    @DisplayName("Should reject enrolling in a null course")
    public void testEnrollNullCourse() {
        assertThrows(IllegalArgumentException.class, () -> student.enrollInCourse(null));
    }

    @Test
    @DisplayName("Should calculate a perfect GPA for all A grades")
    public void testCalculatePerfectGpa() {
        Course course1 = new Course("CS101", "Introduction to Computer Science", 3);
        Course course2 = new Course("MATH101", "Calculus I", 4);

        student.calculateGpa(Map.of(course1, "A", course2, "A"));

        assertEquals(4.0, student.getGpa());
    }

    @Test
    @DisplayName("Should calculate GPA weighted by course credits")
    public void testCalculateWeightedGpa() {
        Course course1 = new Course("CS101", "Introduction to Computer Science", 3);
        Course course2 = new Course("MATH101", "Calculus I", 1);
        Course course3 = new Course("ENG101", "English Composition", 2);
        Course course4 = new Course("HIST101", "World History", 1);
        Course course5 = new Course("BIO101", "Biology", 1);

        student.calculateGpa(Map.of(
                course1, "A",
                course2, "B",
                course3, "F",
                course4, "C",
                course5, "D"));

        assertEquals(2.25, student.getGpa());
    }

    @Test
    @DisplayName("Should reject invalid grades without changing the existing GPA")
    public void testCalculateGpaWithInvalidGrade() {
        student.setGpa(3.2);
        Course course = new Course("CS101", "Introduction to Computer Science", 3);

        assertThrows(IllegalArgumentException.class,
                () -> student.calculateGpa(Map.of(course, "X")));
        assertEquals(3.2, student.getGpa());
    }

    @Test
    @DisplayName("Should reset GPA to zero for an empty grade map")
    public void testCalculateGpaWithEmptyGrades() {
        student.setGpa(3.2);

        student.calculateGpa(Map.of());

        assertEquals(0.0, student.getGpa());
    }
    
    @Test
    @DisplayName("Should set and get GPA correctly")
    public void testGpaSetterGetter() {
        student.setGpa(3.5);
        assertEquals(3.5, student.getGpa());
        
        student.setGpa(4.0);
        assertEquals(4.0, student.getGpa());
        
        student.setGpa(0.0);
        assertEquals(0.0, student.getGpa());
    }
    
    @Test
    @DisplayName("Should throw exception for invalid GPA")
    public void testInvalidGpa() {
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(4.5));
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(-1.0));
    }
    
    @Test
    @DisplayName("Should update student information")
    public void testUpdateStudentInfo() {
        student.setName("Jane Doe");
        student.setEmail("jane@school.edu");
        
        assertEquals("Jane Doe", student.getName());
        assertEquals("jane@school.edu", student.getEmail());
    }
    
    @Test
    @DisplayName("Should generate correct toString representation")
    public void testToString() {
        student.setGpa(3.8);
        String result = student.toString();
        
        assertTrue(result.contains("STU001"));
        assertTrue(result.contains("John Doe"));
        assertTrue(result.contains("john@school.edu"));
        assertTrue(result.contains("age=20"));
        assertTrue(result.contains("3.80"));
    }
    
    @Test
    @DisplayName("Should compare students by ID")
    public void testEqualsAndHashCode() {
        Student student2 = new Student("STU001", "Different Name", "different@school.edu", 20);
        Student student3 = new Student("STU002", "John Doe", "john@school.edu", 20);
        
        assertEquals(student, student2);
        assertNotEquals(student, student3);
        assertEquals(student.hashCode(), student2.hashCode());
    }
}

package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import com.bootcamp.onlineschool.model.StudentNameComparator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit tests for StudentRegistry class
 * Demonstrates:
 * - Testing collections
 * - Testing search and filter operations
 * - Testing sorting
 * - Testing edge cases
 */
@DisplayName("StudentRegistry Class Tests")
public class StudentRegistryTest {
    
    private StudentRegistry registry;
    private Student student1;
    private Student student2;
    private Student student3;
    
    @BeforeEach
    public void setUp() {
        registry = new StudentRegistry();
        student1 = new Student("STU001", "Alice Johnson", "alice@school.edu", 20, 3.8);
        student2 = new Student("STU002", "Bob Smith", "bob@school.edu", 21, 3.5);
        student3 = new Student("STU003", "Charlie Brown", "charlie@school.edu", 19, 3.9);
    }
    
    @Test
    @DisplayName("Should add students to registry")
    public void testAddStudent() {
        registry.addStudent(student1);
        assertEquals(1, registry.getStudentCount());
        
        registry.addStudent(student2);
        assertEquals(2, registry.getStudentCount());
    }
    
    @Test
    @DisplayName("Should throw exception when adding null student")
    public void testAddNullStudent() {
        assertThrows(IllegalArgumentException.class, () -> registry.addStudent(null));
    }
    
    @Test
    @DisplayName("Should throw exception when adding student with invalid email")
    public void testAddStudentWithInvalidEmail() {
        Student invalidStudent = new Student("STU004", "Invalid", "student@gmail.com", 20);
        assertThrows(IllegalArgumentException.class, () -> registry.addStudent(invalidStudent));
    }
    
    @Test
    @DisplayName("Should find student by ID")
    public void testFindStudentById() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        
        Student found = registry.findStudentById("STU001");
        assertNotNull(found);
        assertEquals("Alice Johnson", found.getName());
        
        Student notFound = registry.findStudentById("STU999");
        assertNull(notFound);
    }

    @Test
    @DisplayName("Should find student by email regardless of case")
    public void testFindStudentByEmail() {
        registry.addStudent(student1);
        registry.addStudent(student2);

        assertSame(student1, registry.findStudentByEmail("alice@school.edu"));
        assertSame(student1, registry.findStudentByEmail("ALICE@school.edu"));
        assertNull(registry.findStudentByEmail("unknown@school.edu"));
    }

    @Test
    @DisplayName("Should return null for null or empty email searches")
    public void testFindStudentByEmailWithNullOrEmptyEmail() {
        registry.addStudent(student1);

        assertNull(registry.findStudentByEmail(null));
        assertNull(registry.findStudentByEmail(""));
    }
    
    @Test
    @DisplayName("Should find students by name")
    public void testFindStudentsByName() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> results = registry.findStudentsByName("Charlie");
        assertEquals(1, results.size());
        assertEquals("Charlie Brown", results.get(0).getName());
        
        List<Student> allResults = registry.findStudentsByName("a");
        assertEquals(2, allResults.size()); // Alice and Charlie
    }

    @Test
    @DisplayName("Should find students within an inclusive GPA range")
    public void testFindStudentsByGpaRange() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);

        assertEquals(List.of(student1, student2),
                registry.findStudentsByGpaRange(3.5, 3.8));
        assertTrue(registry.findStudentsByGpaRange(0.0, 1.0).isEmpty());
        assertEquals(List.of(student1, student2, student3),
                registry.findStudentsByGpaRange(0.0, 4.0));
        assertTrue(registry.findStudentsByGpaRange(3.9, 3.0).isEmpty());
    }

    @Test
    @DisplayName("Should find students by exact email domain regardless of case")
    public void testFindStudentsByEmailDomain() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);

        assertEquals(List.of(student1, student2, student3),
                registry.findStudentsByEmailDomain("school.edu"));
        assertEquals(List.of(student1, student2, student3),
                registry.findStudentsByEmailDomain("SCHOOL.EDU"));
        assertTrue(registry.findStudentsByEmailDomain("edu").isEmpty());
        assertTrue(registry.findStudentsByEmailDomain("other-school.edu").isEmpty());
    }

    @Test
    @DisplayName("Should return no students for null or empty email domains")
    public void testFindStudentsByNullOrEmptyEmailDomain() {
        registry.addStudent(student1);

        assertTrue(registry.findStudentsByEmailDomain(null).isEmpty());
        assertTrue(registry.findStudentsByEmailDomain("").isEmpty());
    }

    @Test
    @DisplayName("Should return no matches for filters on an empty registry")
    public void testSearchFiltersOnEmptyRegistry() {
        assertTrue(registry.findStudentsByGpaRange(0.0, 4.0).isEmpty());
        assertTrue(registry.findStudentsByEmailDomain("school.edu").isEmpty());
    }
    
    @Test
    @DisplayName("Should remove student from registry")
    public void testRemoveStudent() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        assertEquals(2, registry.getStudentCount());
        
        boolean removed = registry.removeStudent("STU001");
        assertTrue(removed);
        assertEquals(1, registry.getStudentCount());
        
        boolean notRemoved = registry.removeStudent("STU999");
        assertFalse(notRemoved);
    }
    
    @Test
    @DisplayName("Should sort students by name")
    public void testSortByName() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> sorted = registry.getAllStudentsSortedByName();
        assertEquals(3, sorted.size());
        assertEquals("Alice Johnson", sorted.get(0).getName());
        assertEquals("Bob Smith", sorted.get(1).getName());
        assertEquals("Charlie Brown", sorted.get(2).getName());
    }
    
    @Test
    @DisplayName("Should sort students by GPA descending")
    public void testSortByGpa() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> sorted = registry.getAllStudentsSortedByGpa();
        assertEquals(3, sorted.size());
        assertEquals(3.9, sorted.get(0).getGpa());
        assertEquals(3.8, sorted.get(1).getGpa());
        assertEquals(3.5, sorted.get(2).getGpa());
    }

    @Test
    @DisplayName("Should sort students with a supplied comparator")
    public void testGetAllStudentsSorted() {
        assertTrue(registry.getAllStudentsSorted(new StudentNameComparator()).isEmpty());

        registry.addStudent(student1);
        List<Student> singleStudent = registry.getAllStudentsSorted(new StudentNameComparator());
        assertEquals(List.of(student1), singleStudent);

        registry.addStudent(student2);
        registry.addStudent(student3);
        List<Student> sorted = registry.getAllStudentsSorted(new StudentNameComparator());
        assertEquals(List.of(student1, student2, student3), sorted);
        assertThrows(IllegalArgumentException.class, () -> registry.getAllStudentsSorted(null));
    }

    @Test
    @DisplayName("Should count students in each GPA distribution range")
    public void testGetGpaDistribution() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        registry.addStudent(new Student("STU004", "Dora", "dora@school.edu", 20, 2.5));
        registry.addStudent(new Student("STU005", "Evan", "evan@school.edu", 20, 1.5));
        registry.addStudent(new Student("STU006", "Fiona", "fiona@school.edu", 20, 0.5));

        assertEquals(Map.of("A", 2, "B", 1, "C", 1, "D", 1, "F", 1),
                registry.getGpaDistribution());
    }

    @Test
    @DisplayName("Should classify GPA grade boundaries correctly")
    public void testGetGpaDistributionBoundaries() {
        registry.addStudent(new Student("STU001", "A", "a@school.edu", 20, 3.7));
        registry.addStudent(new Student("STU002", "B", "b@school.edu", 20, 2.7));
        registry.addStudent(new Student("STU003", "C", "c@school.edu", 20, 1.7));
        registry.addStudent(new Student("STU004", "D", "d@school.edu", 20, 1.0));
        registry.addStudent(new Student("STU005", "F", "f@school.edu", 20, 0.99));

        assertEquals(Map.of("A", 1, "B", 1, "C", 1, "D", 1, "F", 1),
                registry.getGpaDistribution());
    }

    @Test
    @DisplayName("Should include zero counts for empty GPA distribution ranges")
    public void testGetGpaDistributionEmpty() {
        assertEquals(Map.of("A", 0, "B", 0, "C", 0, "D", 0, "F", 0),
                registry.getGpaDistribution());
    }

    @Test
    @DisplayName("Should return top students by GPA and break ties by name")
    public void testGetTopStudents() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        Student alex = new Student("STU004", "Alex Smith", "alex@school.edu", 20, 3.8);
        registry.addStudent(alex);

        assertEquals(List.of(student3, alex, student1), registry.getTopStudents(3));
        assertEquals(List.of(student3, alex), registry.getTopStudents(2));
        assertEquals(List.of(student3, alex, student1, student2), registry.getTopStudents(10));
        assertTrue(registry.getTopStudents(0).isEmpty());
        assertThrows(IllegalArgumentException.class, () -> registry.getTopStudents(-1));
    }

    @Test
    @DisplayName("Should return students at or above GPA percentile cutoffs")
    public void testGetStudentsByGpaPercentile() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        Student dora = new Student("STU004", "Dora", "dora@school.edu", 20, 3.0);
        registry.addStudent(dora);

        assertEquals(List.of(student3, student1, student2, dora),
                registry.getStudentsByGpaPercentile(0));
        assertEquals(List.of(student3, student1),
                registry.getStudentsByGpaPercentile(50));
        assertEquals(List.of(student3),
                registry.getStudentsByGpaPercentile(100));
        assertThrows(IllegalArgumentException.class,
                () -> registry.getStudentsByGpaPercentile(-1));
        assertThrows(IllegalArgumentException.class,
                () -> registry.getStudentsByGpaPercentile(101));
    }

    @Test
    @DisplayName("Should handle empty and single-student statistics")
    public void testStatisticsForEmptyAndSingleStudentRegistries() {
        assertTrue(registry.getTopStudents(3).isEmpty());
        assertTrue(registry.getStudentsByGpaPercentile(50).isEmpty());

        registry.addStudent(student1);
        assertEquals(List.of(student1), registry.getTopStudents(3));
        assertEquals(List.of(student1), registry.getStudentsByGpaPercentile(0));
        assertEquals(List.of(student1), registry.getStudentsByGpaPercentile(50));
        assertEquals(List.of(student1), registry.getStudentsByGpaPercentile(100));
    }
    
    @Test
    @DisplayName("Should filter students by GPA threshold")
    public void testGetStudentsWithHighGpa() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        List<Student> highGpa = registry.getStudentsWithHighGpa(3.7);
        assertEquals(2, highGpa.size());
        
        List<Student> veryHighGpa = registry.getStudentsWithHighGpa(3.9);
        assertEquals(1, veryHighGpa.size());
    }
    
    @Test
    @DisplayName("Should calculate average GPA")
    public void testGetAverageGpa() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        registry.addStudent(student3);
        
        double average = registry.getAverageGpa();
        assertEquals((3.8 + 3.5 + 3.9) / 3, average, 0.01);
    }
    
    @Test
    @DisplayName("Should return 0 average GPA for empty registry")
    public void testGetAverageGpaEmpty() {
        assertEquals(0.0, registry.getAverageGpa());
    }
    
    @Test
    @DisplayName("Should clear all students")
    public void testClear() {
        registry.addStudent(student1);
        registry.addStudent(student2);
        assertEquals(2, registry.getStudentCount());
        
        registry.clear();
        assertEquals(0, registry.getStudentCount());
    }
}

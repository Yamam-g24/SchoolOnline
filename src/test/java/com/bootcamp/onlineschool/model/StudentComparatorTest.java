package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Student Comparator Tests")
public class StudentComparatorTest {

    @Test
    @DisplayName("Should sort names case-insensitively and place nulls last")
    public void testStudentNameComparator() {
        Student charlie = new Student("STU001", "Charlie", "charlie@school.edu", 20);
        Student alice = new Student("STU002", "alice", "alice@school.edu", 20);
        Student bob = new Student("STU003", "Bob", "bob@school.edu", 20);
        Student unnamed = new Student("STU004", null, "unnamed@school.edu", 20);
        List<Student> students = new ArrayList<>(Arrays.asList(null, charlie, unnamed, bob, alice));

        students.sort(new StudentNameComparator());

        assertEquals(Arrays.asList(alice, bob, charlie, unnamed, null), students);
    }

    @Test
    @DisplayName("Should sort GPA descending and break ties by name ascending")
    public void testStudentGpaNameComparator() {
        Student alice = new Student("STU001", "Alice", "alice@school.edu", 20, 3.8);
        Student bob = new Student("STU002", "Bob", "bob@school.edu", 20, 3.9);
        Student aaron = new Student("STU003", "Aaron", "aaron@school.edu", 20, 3.8);
        Student unnamed = new Student("STU004", null, "unnamed@school.edu", 20, 3.8);
        List<Student> students = new ArrayList<>(Arrays.asList(alice, null, unnamed, bob, aaron));

        students.sort(new StudentGpaNameComparator());

        assertEquals(Arrays.asList(bob, aaron, alice, unnamed, null), students);
    }

    @Test
    @DisplayName("Should sort email domains then names and place missing values last")
    public void testStudentEmailDomainComparator() {
        Student zulu = new Student("STU001", "Zulu", "zulu@b.edu", 20);
        Student alpha = new Student("STU002", "Alpha", "alpha@A.edu", 20);
        Student beta = new Student("STU003", "Beta", "beta@b.edu", 20);
        Student noEmail = new Student("STU004", "No Email", null, 20);
        List<Student> students = new ArrayList<>(Arrays.asList(beta, null, zulu, noEmail, alpha));

        students.sort(new StudentEmailDomainComparator());

        assertEquals(Arrays.asList(alpha, beta, zulu, noEmail, null), students);
    }

    @Test
    @DisplayName("Should handle empty and single-student lists")
    public void testComparatorsWithEmptyAndSingleLists() {
        StudentNameComparator comparator = new StudentNameComparator();
        List<Student> students = new ArrayList<>();

        students.sort(comparator);
        assertEquals(List.of(), students);

        Student single = new Student("STU001", "Solo", "solo@school.edu", 20);
        students.add(single);
        students.sort(comparator);
        assertEquals(List.of(single), students);
    }
}

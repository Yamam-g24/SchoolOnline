package com.bootcamp.onlineschool;

import com.bootcamp.onlineschool.model.Student;
import com.bootcamp.onlineschool.model.StudentGpaNameComparator;
import java.util.*;
import java.util.stream.Collectors;

/**
 * StudentRegistry class demonstrating:
 * - Collections (ArrayList, HashMap)
 * - Iteration (for-each, Iterator)
 * - Streams API
 * - Lambda expressions
 * - Sorting
 */
public class StudentRegistry {
    private List<Student> students;
    private Map<String, Student> studentMap;
    
    public StudentRegistry() {
        this.students = new ArrayList<>();
        this.studentMap = new HashMap<>();
    }
    
    /**
     * Add a student to the registry
     */
    public void addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        if (!student.isValidEmail()) {
            throw new IllegalArgumentException("Invalid email format");
        }
        students.add(student);
        studentMap.put(student.getStudentId(), student);
    }
    
    /**
     * Remove a student by ID
     */
    public boolean removeStudent(String studentId) {
        Student student = studentMap.remove(studentId);
        if (student != null) {
            students.remove(student);
            return true;
        }
        return false;
    }
    
    /**
     * Find a student by ID
     */
    public Student findStudentById(String studentId) {
        return studentMap.get(studentId);
    }

    /**
     * Find a student by email, ignoring case.
     */
    public Student findStudentByEmail(String email) {
        if (email == null || email.isEmpty()) {
            return null;
        }
        return students.stream()
                .filter(student -> student.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElse(null);
    }
    
    /**
     * Find students by name (partial match)
     */
    public List<Student> findStudentsByName(String name) {
        return students.stream()
                .filter(s -> s.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Find students whose GPA is within the inclusive range.
     */
    public List<Student> findStudentsByGpaRange(double min, double max) {
        return students.stream()
                .filter(student -> student.getGpa() >= min && student.getGpa() <= max)
                .collect(Collectors.toList());
    }

    /**
     * Find students whose email domain exactly matches the supplied domain,
     * ignoring case.
     */
    public List<Student> findStudentsByEmailDomain(String domain) {
        if (domain == null || domain.isEmpty()) {
            return Collections.emptyList();
        }
        return students.stream()
                .filter(student -> {
                    String email = student.getEmail();
                    int atIndex = email == null ? -1 : email.lastIndexOf('@');
                    return atIndex >= 0
                            && email.substring(atIndex + 1).equalsIgnoreCase(domain);
                })
                .collect(Collectors.toList());
    }

    /**
     * Get all students sorted with the supplied comparator.
     *
     * @throws IllegalArgumentException if the comparator is null
     */
    public List<Student> getAllStudentsSorted(Comparator<Student> comparator) {
        if (comparator == null) {
            throw new IllegalArgumentException("Comparator cannot be null");
        }
        return students.stream()
                .sorted(comparator)
                .collect(Collectors.toList());
    }

    /**
     * Count students in each GPA letter-grade range.
     *
     * @return counts for A, B, C, D, and F, including categories with no students
     * @throws IllegalArgumentException if a student has a GPA outside 0.0 to 4.0
     */
    public Map<String, Integer> getGpaDistribution() {
        Map<String, Long> counts = students.stream()
                .collect(Collectors.groupingBy(
                        student -> getGpaLetterGrade(student.getGpa()),
                        LinkedHashMap::new,
                        Collectors.counting()));

        Map<String, Integer> distribution = new LinkedHashMap<>();
        for (String grade : List.of("A", "B", "C", "D", "F")) {
            distribution.put(grade, Math.toIntExact(counts.getOrDefault(grade, 0L)));
        }
        return distribution;
    }

    /**
     * Get up to {@code n} students by GPA descending, breaking ties by name.
     *
     * @throws IllegalArgumentException if {@code n} is negative
     */
    public List<Student> getTopStudents(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Number of students cannot be negative");
        }
        return students.stream()
                .sorted(new StudentGpaNameComparator())
                .limit(n)
                .collect(Collectors.toList());
    }

    /**
     * Find students at or above the requested GPA percentile.
     * The cutoff uses linear interpolation between sorted GPA values.
     *
     * @throws IllegalArgumentException if percentile is outside 0 to 100 or not finite
     */
    public List<Student> getStudentsByGpaPercentile(double percentile) {
        if (!Double.isFinite(percentile) || percentile < 0.0 || percentile > 100.0) {
            throw new IllegalArgumentException("Percentile must be between 0 and 100");
        }
        if (students.isEmpty()) {
            return Collections.emptyList();
        }

        double[] sortedGpas = students.stream()
                .mapToDouble(Student::getGpa)
                .sorted()
                .toArray();
        double position = percentile / 100.0 * (sortedGpas.length - 1);
        int lowerIndex = (int) Math.floor(position);
        int upperIndex = (int) Math.ceil(position);
        double fraction = position - lowerIndex;
        double cutoff = sortedGpas[lowerIndex]
                + (sortedGpas[upperIndex] - sortedGpas[lowerIndex]) * fraction;

        return students.stream()
                .filter(student -> student.getGpa() >= cutoff)
                .sorted(new StudentGpaNameComparator())
                .collect(Collectors.toList());
    }
    
    /**
     * Get all students sorted by name
     */
    public List<Student> getAllStudentsSortedByName() {
        return students.stream()
                .sorted(Comparator.comparing(Student::getName))
                .collect(Collectors.toList());
    }
    
    /**
     * Get all students sorted by GPA (descending)
     */
    public List<Student> getAllStudentsSortedByGpa() {
        return students.stream()
                .sorted(Comparator.comparingDouble(Student::getGpa).reversed())
                .collect(Collectors.toList());
    }
    
    /**
     * Get students with GPA above threshold
     */
    public List<Student> getStudentsWithHighGpa(double threshold) {
        return students.stream()
                .filter(s -> s.getGpa() >= threshold)
                .collect(Collectors.toList());
    }
    
    /**
     * Display all students
     */
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students in registry");
            return;
        }
        students.forEach(System.out::println);
    }
    
    /**
     * Get total number of students
     */
    public int getStudentCount() {
        return students.size();
    }
    
    /**
     * Get average GPA
     */
    public double getAverageGpa() {
        if (students.isEmpty()) {
            return 0.0;
        }
        return students.stream()
                .mapToDouble(Student::getGpa)
                .average()
                .orElse(0.0);
    }
    
    /**
     * Clear all students
     */
    public void clear() {
        students.clear();
        studentMap.clear();
    }

    private String getGpaLetterGrade(double gpa) {
        if (!Double.isFinite(gpa) || gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        }
        if (gpa >= 3.7) return "A";
        if (gpa >= 2.7) return "B";
        if (gpa >= 1.7) return "C";
        if (gpa >= 1.0) return "D";
        return "F";
    }
}

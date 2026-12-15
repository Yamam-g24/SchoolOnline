package com.bootcamp.onlineschool.model;

import java.util.Comparator;

/**
 * Sorts students by GPA descending, then by name ascending.
 */
public class StudentGpaNameComparator implements Comparator<Student> {
    @Override
    public int compare(Student first, Student second) {
        if (first == null) return second == null ? 0 : 1;
        if (second == null) return -1;

        int gpaOrder = Double.compare(second.getGpa(), first.getGpa());
        if (gpaOrder != 0) {
            return gpaOrder;
        }

        String firstName = first.getName();
        String secondName = second.getName();
        if (firstName == null) return secondName == null ? 0 : 1;
        if (secondName == null) return -1;
        return firstName.compareTo(secondName);
    }
}

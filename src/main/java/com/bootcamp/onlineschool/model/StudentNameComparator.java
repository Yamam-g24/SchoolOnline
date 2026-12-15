package com.bootcamp.onlineschool.model;

import java.util.Comparator;

/**
 * Sorts students by name without regard to case.
 */
public class StudentNameComparator implements Comparator<Student> {
    @Override
    public int compare(Student first, Student second) {
        if (first == null) return second == null ? 0 : 1;
        if (second == null) return -1;
        return Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER)
                .compare(first.getName(), second.getName());
    }
}

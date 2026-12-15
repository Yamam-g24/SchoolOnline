package com.bootcamp.onlineschool.model;

import java.util.Comparator;

/**
 * Sorts students by email domain, then by name.
 */
public class StudentEmailDomainComparator implements Comparator<Student> {
    private final StudentNameComparator nameComparator = new StudentNameComparator();

    @Override
    public int compare(Student first, Student second) {
        if (first == null) return second == null ? 0 : 1;
        if (second == null) return -1;

        int domainOrder = Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER)
                .compare(getDomain(first.getEmail()), getDomain(second.getEmail()));
        if (domainOrder != 0) {
            return domainOrder;
        }
        return nameComparator.compare(first, second);
    }

    private String getDomain(String email) {
        if (email == null) {
            return null;
        }
        int atIndex = email.lastIndexOf('@');
        if (atIndex < 0 || atIndex == email.length() - 1) {
            return null;
        }
        return email.substring(atIndex + 1);
    }
}

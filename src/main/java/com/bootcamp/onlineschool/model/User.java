package com.bootcamp.onlineschool.model;

import java.util.Objects;

/**
 * Base class for users of the online school.
 */
public abstract class User {
    private String id;
    private String name;
    private String email;

    /**
     * Create a user with shared identity and contact information.
     */
    protected User(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    /**
     * Get the user's ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Set the user's ID.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Get the user's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the user's name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the user's email address.
     */
    public String getEmail() {
        return email;
    }

    /**
     * Set the user's email address.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Get the role represented by this user.
     */
    public abstract String getRole();

    /**
     * Return a string containing the user's role and shared details.
     */
    @Override
    public String toString() {
        return String.format("%s{id='%s', name='%s', email='%s'}",
                getRole(), id, name, email);
    }

    /**
     * Compare users by concrete type and ID.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(id, user.id);
    }

    /**
     * Return a hash code based on the user's ID.
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

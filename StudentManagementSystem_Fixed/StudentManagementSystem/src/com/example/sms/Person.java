package com.example.sms;

import java.io.Serializable;

/**
 * Base class demonstrating inheritance.
 */
public abstract class Person implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private String email;
    private String phone;

    protected Person(String name, String email, String phone) {
        setName(name);
        setEmail(email);
        setPhone(phone);
    }

    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Name is required.");
        this.name = name.trim();
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email == null ? "" : email.trim(); }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone == null ? "" : phone.trim(); }

    public abstract String getRole();
}

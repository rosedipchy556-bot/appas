package com.appas.factory;

import com.appas.models.*;
import java.util.concurrent.atomic.AtomicInteger;

public class UserFactory {

    private static final AtomicInteger studentCounter = new AtomicInteger(118);
    private static final AtomicInteger teacherCounter = new AtomicInteger(23);
    private static final AtomicInteger adminCounter   = new AtomicInteger(4);

    /** Preview next ID without incrementing the counter */
    public static String generateId(String role) {
        switch (role.toLowerCase()) {
            case "student": return String.format("STU-%04d", studentCounter.get() + 1);
            case "teacher": return String.format("TCH-%04d", teacherCounter.get() + 1);
            case "admin":   return String.format("ADM-%04d", adminCounter.get() + 1);
            default: throw new IllegalArgumentException("Unknown role: " + role);
        }
    }

    public static User createUser(String role, String fullName, String email, String password) {
        switch (role.toLowerCase()) {
            case "student": {
                int n = studentCounter.incrementAndGet();
                String id = String.format("STU-%04d", n);
                return new Student(id, fullName, email, password, id, "Grade 3", "A");
            }
            case "teacher": {
                int n = teacherCounter.incrementAndGet();
                String id = String.format("TCH-%04d", n);
                return new Teacher(id, fullName, email, password, id, "Computer Science", "Java");
            }
            case "admin": {
                int n = adminCounter.incrementAndGet();
                String id = String.format("ADM-%04d", n);
                return new Admin(id, fullName, email, password, 1);
            }
            default: throw new IllegalArgumentException("Unknown role: " + role);
        }
    }
}

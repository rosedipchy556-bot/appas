package com.appas.repository;

import com.appas.models.*;

import java.util.*;

public class UserRepository {
    private static UserRepository instance;
    private final Map<String, User> users = new LinkedHashMap<>();

    private UserRepository() {
        // Seed demo users
        users.put("student@appas.edu", new Student("STU-0001","Sita Rai","student@appas.edu","password","STU-0001","Grade 3","A"));
        users.put("teacher@appas.edu", new Teacher("TCH-0001","Mr. Sharma","teacher@appas.edu","password","TCH-0001","Computer Science","Java"));
        users.put("admin@appas.edu",   new Admin("ADM-0001","System Admin","admin@appas.edu","password",1));
    }

    public static UserRepository getInstance() {
        if (instance == null) instance = new UserRepository();
        return instance;
    }

    public Optional<User> findByEmail(String email) {
        return Optional.ofNullable(users.get(email.toLowerCase()));
    }

    public boolean authenticate(String email, String password) {
        return findByEmail(email)
                .map(u -> u.getPassword().equals(password))
                .orElse(false);
    }

    public void save(User user) {
        users.put(user.getEmail().toLowerCase(), user);
    }

    public boolean exists(String email) {
        return users.containsKey(email.toLowerCase());
    }

    public Collection<User> findAll() {
        return users.values();
    }
}

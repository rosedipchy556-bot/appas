package com.appas.models;

public abstract class User {
    protected String userId;
    protected String fullName;
    protected String email;
    protected String password;
    protected String role;

    public User(String userId, String fullName, String email, String password, String role) {
        this.userId = userId;
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public abstract String getDashboardTitle();

    public String getUserId()   { return userId; }
    public String getFullName() { return fullName; }
    public String getEmail()    { return email; }
    public String getPassword() { return password; }
    public String getRole()     { return role; }

    public String getInitials() {
        String[] parts = fullName.trim().split("\\s+");
        if (parts.length >= 2)
            return ("" + parts[0].charAt(0) + parts[1].charAt(0)).toUpperCase();
        return fullName.substring(0, Math.min(2, fullName.length())).toUpperCase();
    }
}

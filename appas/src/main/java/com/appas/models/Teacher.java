package com.appas.models;

public class Teacher extends User {
    private String teacherId;
    private String department;
    private String subject;

    public Teacher(String userId, String fullName, String email, String password,
                   String teacherId, String department, String subject) {
        super(userId, fullName, email, password, "Teacher");
        this.teacherId = teacherId;
        this.department = department;
        this.subject = subject;
    }

    @Override
    public String getDashboardTitle() { return "Teacher Dashboard"; }

    public String getTeacherId()  { return teacherId; }
    public String getDepartment() { return department; }
    public String getSubject()    { return subject; }
}

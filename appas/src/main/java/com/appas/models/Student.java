package com.appas.models;

public class Student extends User {
    private String enrolledNo;
    private String grade;
    private String section;

    public Student(String userId, String fullName, String email, String password,
                   String enrolledNo, String grade, String section) {
        super(userId, fullName, email, password, "Student");
        this.enrolledNo = enrolledNo;
        this.grade = grade;
        this.section = section;
    }

    @Override
    public String getDashboardTitle() { return "Student Dashboard"; }

    public String getEnrolledNo() { return enrolledNo; }
    public String getGrade()      { return grade; }
    public String getSection()    { return section; }
}

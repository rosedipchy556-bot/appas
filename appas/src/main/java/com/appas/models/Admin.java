package com.appas.models;

public class Admin extends User {
    private int adminLevel;

    public Admin(String userId, String fullName, String email, String password, int adminLevel) {
        super(userId, fullName, email, password, "Admin");
        this.adminLevel = adminLevel;
    }

    @Override
    public String getDashboardTitle() { return "Admin Control Panel"; }

    public int getAdminLevel() { return adminLevel; }
}

package com.abayomi.mentormanager.model;

import com.abayomi.mentormanager.security.Role;

public class User {

    private String id;
    private String name;
    private String email;
    private String password;
    private Role role;

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}

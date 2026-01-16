package com.abayomi.mentormanager.service;

import com.abayomi.mentormanager.model.User;
import com.abayomi.mentormanager.repository.UserRepository;
import com.abayomi.mentormanager.security.Role;
import org.bson.Document;

public class AuthService {

    private final UserRepository repo = new UserRepository();

    public User login(String email, String password) {
        Document doc = repo.findByEmail(email);

        if (doc == null) return null;
        if (!doc.getString("password").equals(password)) return null;

        User user = new User();
        user.setRole(Role.valueOf(doc.getString("role")));
        return user;
    }
}

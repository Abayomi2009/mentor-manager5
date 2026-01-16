package com.abayomi.mentormanager.security;

import com.abayomi.mentormanager.model.User;

public class SessionContext {

    private static User currentUser;

    public static User getCurrentUser() {
        return currentUser;
    }

    public static void setCurrentUser(User user) {
        currentUser = user;
    }
}

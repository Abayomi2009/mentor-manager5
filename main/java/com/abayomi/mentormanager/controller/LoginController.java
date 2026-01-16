package com.abayomi.mentormanager.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label errorLabel;

    private String role;

    public void setRole(String role) {
        this.role = role;
        System.out.println("Logging in as: " + role);
    }

    @FXML
    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if(username.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Please enter username and password");
            return;
        }

        // For now just print role
        System.out.println("Username: " + username + ", Role: " + role);
        errorLabel.setText("Login successful (check console)");
    }
}

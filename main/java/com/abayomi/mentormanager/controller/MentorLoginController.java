package com.abayomi.mentormanager.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class MentorLoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Button loginBtn;

    @FXML
    public void initialize() {
        loginBtn.setOnAction(e -> handleLogin());
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            showAlert("Missing Information", "Please enter your login details.");
            return;
        }

        // TODO: Replace with real mentor authentication
        if (username.equals("mentor") && password.equals("1234")) {
            showAlert("Welcome Back", "Access granted. Ready to make an impact.");
        } else {
            showAlert("Access Denied", "Invalid mentor credentials.");
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

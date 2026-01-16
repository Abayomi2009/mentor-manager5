package com.abayomi.mentormanager.controller;

import com.abayomi.mentormanager.controller.SceneSwitcher;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Window;

public class StudentSignupController {

    @FXML private TextField nameField;
    @FXML private TextField usernameField;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private Button signupBtn;
    @FXML private Hyperlink backToLoginLink;

    @FXML
    public void initialize() {
        signupBtn.setOnAction(e -> handleSignup());
        backToLoginLink.setOnAction(e -> goBackToLogin());
    }

    private void handleSignup() {
        String name = nameField.getText().trim();
        String username = usernameField.getText().trim();
        String email = emailField.getText().trim();
        String password = passwordField.getText();
        String confirm = confirmPasswordField.getText();

        if (name.isEmpty() || username.isEmpty() || email.isEmpty()
                || password.isEmpty() || confirm.isEmpty()) {
            showAlert("Incomplete Form", "Please fill in all fields.");
            return;
        }

        if (!password.equals(confirm)) {
            showAlert("Password Error", "Passwords do not match.");
            return;
        }

        // TODO: Save student to database
        showAlert("Account Created", "Your student account has been created.");

        // Optionally, navigate to login after signup
        Window window = signupBtn.getScene().getWindow();
        SceneSwitcher.switchScene(
                window,
                "/com/abayomi/mentormanager/student/student_login.fxml",
                "Student Login"
        );
    }

    private void goBackToLogin() {
        Window window = backToLoginLink.getScene().getWindow();
        SceneSwitcher.switchScene(
                window,
                "/com/abayomi/mentormanager/student/student_login.fxml",
                "Student Login"
        );
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}

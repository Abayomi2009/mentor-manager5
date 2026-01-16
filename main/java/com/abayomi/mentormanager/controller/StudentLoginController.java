package com.abayomi.mentormanager.controller;

import com.abayomi.mentormanager.controller.SceneSwitcher;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Window;

public class StudentLoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Button loginBtn;
    @FXML private Hyperlink signupLink;

    @FXML
    public void initialize() {
        loginBtn.setOnAction(e -> handleLogin());
        signupLink.setOnAction(e -> goToSignup());
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();

        if(username.isEmpty() || password.isEmpty()) {
            showAlert("Error", "Please enter username and password");
            return;
        }

        // TODO: Replace with actual authentication logic
        if(username.equals("student") && password.equals("1234")) {
            showAlert("Success", "Login successful!");

            // Navigate to Student Dashboard safely
            Window window = loginBtn.getScene().getWindow();
            SceneSwitcher.switchScene(
                    window,
                    "/com/abayomi/mentormanager/student/student_dashboard.fxml",
                    "Student Dashboard"
            );

        } else {
            showAlert("Error", "Invalid credentials");
        }
    }

    @FXML
    private void goBackToLogin() {
        Stage stage = (Stage) backToLoginLink.getScene().getWindow();
        SceneSwitcher.switchScene(
                stage,
                "/com/abayomi/mentormanager/student/student_login.fxml",
                "Student Login"
        );
    }


    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}

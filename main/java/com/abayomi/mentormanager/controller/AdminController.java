package com.abayomi.mentormanager.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;

public class AdminController {

    @FXML private Button manageStudentsBtn;
    @FXML private Button manageMentorsBtn;
    @FXML private Button viewSessionsBtn;
    @FXML private Button logoutBtn;

    @FXML
    public void initialize() {
        manageStudentsBtn.setOnAction(e -> showInfo("Manage Students"));
        manageMentorsBtn.setOnAction(e -> showInfo("Manage Mentors"));
        viewSessionsBtn.setOnAction(e -> showInfo("View Sessions"));
        logoutBtn.setOnAction(e -> showInfo("Logout"));
    }

    private void showInfo(String action) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Admin Action");
        alert.setHeaderText(null);
        alert.setContentText(action + " clicked");
        alert.showAndWait();
    }
}

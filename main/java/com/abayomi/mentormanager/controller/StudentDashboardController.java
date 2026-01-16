package com.abayomi.mentormanager.controller;


import javafx.fxml.FXML;
import javafx.scene.control.ListView;

public class StudentDashboardController {

    @FXML private ListView<String> sessionsList;
    @FXML private ListView<String> attendanceList;
    @FXML private ListView<String> topicsList;

    @FXML
    public void initialize() {
        // Dummy data for demo
        sessionsList.getItems().addAll("Math Session - 01/01/2026", "Science Session - 02/01/2026");
        attendanceList.getItems().addAll("01/01/2026: Present", "02/01/2026: Absent");
        topicsList.getItems().addAll("Algebra", "Photosynthesis");
    }
}

package com.abayomi.mentormanager.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class UserCreatedController {

    public void goToDashboard(ActionEvent event) {
        try {
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource())
                    .getScene().getWindow();

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/abayomi/mentormanager/view/dashboard.fxml")
            );

            Scene scene = new Scene(loader.load());
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

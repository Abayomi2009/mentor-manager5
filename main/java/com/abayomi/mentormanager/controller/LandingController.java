package com.abayomi.mentormanager.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

public class LandingController {


    @FXML
    private void mentorLogin(javafx.event.ActionEvent event) {
        System.out.println("Student button clicked");

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/mentorLogin.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage = (Stage) ((javafx.scene.Node) event.getSource())
                    .getScene()
                    .getWindow();

            stage.setScene(scene);
            stage.setTitle("Mentor Login - MentorMates");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void studentLogin(javafx.event.ActionEvent event) {
        System.out.println("Student button clicked");

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/StudentLogin.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage = (Stage) ((javafx.scene.Node) event.getSource())
                    .getScene()
                    .getWindow();

            stage.setScene(scene);
            stage.setTitle("Student Login - MentorMates");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void adminLogin(javafx.event.ActionEvent event) {
        System.out.println("Admin button clicked");

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/fxml/admin.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage = (Stage) ((javafx.scene.Node) event.getSource())
                    .getScene()
                    .getWindow();

            stage.setScene(scene);
            stage.setTitle("Admin Login - MentorMates");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



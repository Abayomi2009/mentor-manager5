package com.abayomi.mentormanager.controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneSwitcher {

    /**
     * Switches scenes safely in JavaFX 21.
     * @param stage The current Stage
     * @param fxmlPath The FXML file path (from resources, e.g., "/com/abayomi/mentormanager/student/student_login.fxml")
     * @param title The window title
     */
    public static void switchScene(Stage stage, String fxmlPath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(SceneSwitcher.class.getResource(fxmlPath));
            Scene scene = new Scene(loader.load());

            stage.setTitle(title);
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

package edu.utsa.cs3443.replate;

import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * JavaFX application entry point that creates the scene manager, registers the application's screens, and displays the dashboard.
 */
public class RePlateLauncher extends Application {

    /**
     * Creates and registers the application scenes, selects the dashboard as the initial screen, and displays the primary stage.
     * @param stage the stage value
     */
    @Override
    public void start(Stage stage) throws IOException {
        try {
            SceneManager sceneManager = new SceneManager(stage);

            sceneManager.addScene("dashboard", "dashboard.fxml");
            sceneManager.addScene("add-food", "add-food.fxml");
            sceneManager.addScene("food-pantry", "food-pantry.fxml");
            sceneManager.addScene("expired-food", "expired-food.fxml");
            sceneManager.addScene("edit-food", "edit-food.fxml");

            sceneManager.switchScene("dashboard");
            System.out.println(sceneManager.getMap());

            stage.setTitle("RePlate");
            stage.setMinWidth(960);
            stage.setMinHeight(540);
//            stage.setResizable(false);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

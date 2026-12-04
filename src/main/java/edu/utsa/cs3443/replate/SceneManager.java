package edu.utsa.cs3443.replate;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Loads, caches, and switches between the JavaFX scenes used by the application.
 */
public class SceneManager {

    private final Stage stage;
    private FXMLLoader loader;

    // Stores previously loaded scenes
    private final Map<String, Scene> scenes = new HashMap<>(){
        /**
         * Returns a compact representation containing the names of registered scenes.
         *
         * @return the registered scene names enclosed in braces
         */
        @Override
        public String toString() {
            return "{" + this.entrySet().stream().map(entry -> entry.getKey()).collect(Collectors.joining(", ")) + "}";
        }
    };

    private final Map<String, Object> controllers = new HashMap<>();

    /**
     * Creates a scene manager associated with the primary application stage.
     * @param stage the stage value
     */
    public SceneManager(Stage stage) {
        this.stage = stage;
    }

    // Load and cache a scene

    /**
     * Loads an FXML resource, injects this scene manager into SceneAware controllers, and caches the resulting scene and controller under the supplied name.
     * @param name the name value
     * @param fxmlPath the fxmlPath value
     */
    public void addScene(String name, String fxmlPath) {

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(fxmlPath)
            );

            Parent root = loader.load();

            Object controller = loader.getController();

            if (controller instanceof SceneAware aware) {
                aware.setSceneManager(this);
            }

            scenes.put(name, new Scene(root));
            controllers.put(name, controller);

            System.out.println("Loaded scene: " + name);

        } catch (Exception e) {

            System.err.println(
                    "Failed to load scene: " + name
            );

            e.printStackTrace();

            throw new RuntimeException(
                    "Unable to load " + fxmlPath, e
            );
        }
    }

    // Switch to a cached scene
    /**
     * Displays a previously loaded scene by its registered name. If no scene has that name, the current scene is left unchanged.
     * @param name the name value
     */
    public void switchScene(String name) {

        Scene scene = scenes.get(name);

        if (scene != null) {
            stage.setScene(scene);
        } else {
            System.out.println("Scene not found: " + name);
        }
    }

    /**
     * Returns the controller associated with a registered scene name.
     * @param name the name value
     * @return the getController result
     */
    public Object getController(String name) {
        return controllers.get(name);
    }

    /**
     * Returns the FXMLLoader stored by this scene manager.
     * @return the getLoader result
     */
    public FXMLLoader getLoader() {
        return loader;
    }

    /**
     * Returns the scene currently displayed by the primary stage.
     * @return the getScene result
     */
    public Scene getScene() {
        return stage.getScene();
    }

    /**
     * Returns the map of registered scene names and their cached scenes.
     * @return the getMap result
     */
    public Map<String, Scene> getMap() {
        return scenes;
    }

    /**
     * Returns the primary stage managed by this scene manager.
     * @return the getStage result
     */
    public Stage getStage() {
        return stage;
    }
}

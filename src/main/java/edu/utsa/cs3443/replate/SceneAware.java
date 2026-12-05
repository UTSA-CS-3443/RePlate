package edu.utsa.cs3443.replate;

/**
 * Defines the contract for controllers that receive a SceneManager after their FXML view is loaded.
 */
public interface SceneAware {
    void setSceneManager(SceneManager sceneManager);
}

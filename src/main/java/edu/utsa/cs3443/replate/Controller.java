package edu.utsa.cs3443.replate;
import edu.utsa.cs3443.replate.model.Food;

/**
 * Provides shared navigation behavior for screen controllers by using the application's SceneManager.
 */
public class Controller implements SceneAware {
    private SceneManager sceneManager;

    /**
     * Sets the scene manager used to navigate between application screens.
     * @param sceneManager the sceneManager value
     */
    @Override
    public void setSceneManager(SceneManager sceneManager) {
        this.sceneManager = sceneManager;
    }
    /**
     * Displays the dashboard screen.
     */
    public void openDashboardScene() {
        sceneManager.switchScene("dashboard");
    }
    /**
     * Displays the add-food screen.
     */
    public void openAddScene() {
        sceneManager.switchScene("add-food");
    }
    /**
     * Displays the pantry screen.
     */
    public void openPantryScene() {
        sceneManager.switchScene("food-pantry");
    }
    /**
     * Displays the expired-food screen and refreshes its contents before use.
     */
    public void openExpiredFoodScene() {

        sceneManager.switchScene("expired-food");

        ExpiredFoodController controller = (ExpiredFoodController)
                sceneManager.getController("expired-food");

        if (controller != null) {
            controller.refreshExpiredFoods();
        }

    }

    /**
     * Opens the edit screen and supplies the food item that should be edited.
     * @param food the food value
     */
    public void openEditScene(Food food) {
        UpdateFoodController editController =
                (UpdateFoodController) sceneManager.getController("edit-food");
        editController.setSelectedFood(food);
        sceneManager.switchScene("edit-food");
    }
}

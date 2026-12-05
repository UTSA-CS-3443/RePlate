package edu.utsa.cs3443.replate;

import edu.utsa.cs3443.replate.model.Food;
import edu.utsa.cs3443.replate.model.PantryManager;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.util.Optional;

/**
 * Controller for the Edit Food screen. Shows a selected food's info and
 * lets the user update or remove it.
 *
 * @author Rudy
 */
public class UpdateFoodController extends Controller{

    private PantryManager pantryManager;
    private Food selectedFood;

    @FXML private TextField nameField;
    @FXML private TextField quantityField;
    @FXML private Label label_header_main;
    @FXML private Label label_header_super;
    @FXML private ComboBox<String> categoryBox;
    @FXML private ComboBox<String> unitBox;
    @FXML private TextField notesField;
    @FXML private DatePicker expireDatePicker;

    /**
     * Runs after the FXML loads. Gets the shared pantry and fills the
     * category and unit dropdowns.
     */
    @FXML
    public void initialize() {
        pantryManager = PantryManager.getInstance();
        categoryBox.getItems().addAll(
                "Vegetable", "Fruit", "Dairy", "Meat", "Grain", "Bakery", "Pantry");
        unitBox.getItems().addAll(
                "each", "unit", "cup", "bunch", "bag", "package", "bottle", "g", "oz", "lb");

    }

    /**
     * Sets the pantry manager this screen updates.
     *
     * @param pantryManager the pantry manager to use
     */
    public void setPantryManager(PantryManager pantryManager) {
        this.pantryManager = pantryManager;
    }

    /**
     * Fills the form with the given food's info so it can be edited.
     *
     * @param food the food to edit
     */
    public void setSelectedFood(Food food) {
        selectedFood = food;
        nameField.setText(food.getName());
        quantityField.setText(String.valueOf(food.getQuantity()));
        unitBox.setValue(food.getUnit());
        categoryBox.setValue(food.getCategory());
        notesField.setText(food.getNotes() == null ? "" : food.getNotes());
        label_header_main.setText(food.getName());
        expireDatePicker.setValue(food.getExpireDate());
        label_header_super.setText(selectedFood.getCategory());
    }

    /**
     * Saves the changes to the selected food and goes back to the pantry.
     */
    @FXML
    public void updateFood() {
        selectedFood.setName(nameField.getText());
        selectedFood.setQuantity(Double.parseDouble(quantityField.getText()));
        selectedFood.setUnit(unitBox.getValue());
        selectedFood.setCategory(categoryBox.getValue());
        selectedFood.setNotes(notesField.getText().trim());
        selectedFood.setExpireDate(expireDatePicker.getValue());

        pantryManager.updateFood(selectedFood);
        openPantryScene();
    }

    /**
     * Asks the user to confirm, then deletes the selected food and goes
     * back to the pantry.
     */
    @FXML
    public void onRemoveClick() {
        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setHeaderText("Delete " + selectedFood.getName() + "?");
        Optional<ButtonType> result = confirmation.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            pantryManager.deleteFood(selectedFood);
            openPantryScene();
        }
    }

    /**
     * Goes back to the pantry without saving any changes.
     */
    @FXML
    public void onCancelClick() {
        openPantryScene();
    }
}
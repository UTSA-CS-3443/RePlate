
package edu.utsa.cs3443.replate;

import edu.utsa.cs3443.replate.model.Food;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.time.format.DateTimeFormatter;
import java.util.function.BiConsumer;

/**
 * Controls an individual expired-food row, displaying its details and reporting checkbox selection changes.
 */
public class ExpiredFoodCellController {

    @FXML private CheckBox selectCheckBox;
    @FXML private ImageView categoryIcon;
    @FXML private Label foodNameLabel;
    @FXML private Label quantityLabel;
    @FXML private Label expirationLabel;

    private Food food;
    private BiConsumer<Food, Boolean> selectionAction;

    /**
     * Sets the callback invoked when the food row's selection checkbox changes.
     * @param BiConsumer<Food the BiConsumer<Food value
     * @param selectionAction the selectionAction value
     */
    public void setSelectionAction(BiConsumer<Food, Boolean> selectionAction) {
        this.selectionAction = selectionAction;
    }

    /**
     * Connects the selection checkbox to the configured selection callback.
     */
    @FXML
    private void initialize() {
        selectCheckBox.setOnAction(event -> {
            selectionAction.accept(food, selectCheckBox.isSelected());
        });
    }

    /**
     * Sets whether this row's checkbox is selected.
     * @param selected the selected value
     */
    public void setSelected(boolean selected) {
        selectCheckBox.setSelected(selected);
    }

    /**
     * Populates the row with the supplied food item's name, category icon, quantity, and expiration date.
     * @param food the food value
     */
    public void setFood(Food food) {
        this.food = food;

        foodNameLabel.setText(food.getName());

        categoryIcon.setImage(
                getCategoryIcon(food.getCategory())
        );

        quantityLabel.setText(
                food.getQuantity() + " " + food.getUnit()
        );

        if (food.getExpireDate() != null) {
            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("MMM dd");

            expirationLabel.setText(
                    food.getExpireDate().format(formatter)
            );
        } else {
            expirationLabel.setText("");
        }

        System.out.println("Displaying expired food: " + food.getName());
    }

    /**
     * Loads the image associated with a food category.
     * @param category the category value
     * @return the getCategoryIcon result
     */
    private Image getCategoryIcon(String category) {
        String path;

        switch (category.toLowerCase()) {
            case "vegetable":
                path = "/images/vegetable_icon.png";
                break;
            case "fruit":
                path = "/images/fruit_icon.png";
                break;
            case "dairy":
                path = "/images/dairy_icon.png";
                break;
            case "meat":
            case "protein":
                path = "/images/protein_icon.png";
                break;
            case "grain":
            case "bakery":
                path = "/images/grain_icon.png";
                break;
            default:
                path = "/images/misc_icon.png";
                break;
        }

        java.net.URL imageUrl = getClass().getResource(path);

        if (imageUrl == null) {
            System.err.println("Category image not found: " + path);
            return null;
        }

        return new Image(imageUrl.toExternalForm());
        /*
        return new Image(
                getClass().getResource(path).toExternalForm()
        );

         */
    }


}

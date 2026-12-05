package edu.utsa.cs3443.replate;

import edu.utsa.cs3443.replate.model.Food;
import edu.utsa.cs3443.replate.model.PantryManager;

import javafx.collections.ObservableList;
import javafx.collections.ListChangeListener;
import javafx.collections.transformation.FilteredList;
import java.util.Comparator;

import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.control.*;

import java.io.IOException;

/**
 * Controls the pantry screen, displaying food items and applying text-search and category filters.
 */
public class PantryController extends Controller{
    private PantryManager pm;
    private ObservableList<Food> masterPantry;
    private FilteredList<Food> filteredPantry;
    private SortedList<Food> sortedPantry;
    private boolean sortAscending = true;
    private String selectedCategory = "All";

    @FXML
    private ListView<Food> pantryList;

    @FXML
    private TextField searchBar;
    @FXML
    private Button allButton;
    @FXML
    private Button veggiesButton;
    @FXML
    private Button dairyButton;
    @FXML
    private Button proteinButton;
    @FXML
    private Button fruitButton;
    @FXML
    private Button grainsButton;
    @FXML
    private Button miscButton;

    @FXML
    private Button sortDateButton;


    /**
     * Creates a pantry screen controller.
     */
    public PantryController(){
        System.out.println("PantryController Instantiated");
    }

    /**
     * Loads the shared pantry data, configures the filtered list, and creates the reusable food-row cells.
     */
    @FXML
    public void initialize() {
        pm = PantryManager.getInstance();
        masterPantry = pm.getFoodPantryList();

        filteredPantry = new FilteredList<>(
                masterPantry, food -> true);

        sortedPantry = new SortedList<>(filteredPantry);

        pantryList.setItems(sortedPantry);
        updateFilterHighlight(allButton);

        pantryList.setCellFactory(listView -> new ListCell<Food>() {

            private HBox row;
            private FoodCellController cellController;

            {
                try {
                    FXMLLoader loader = new FXMLLoader(
                            getClass().getResource("food-cell.fxml"));

                    row = loader.load();
                    cellController = loader.getController();

                    cellController.setEditAction(food -> openEditFood(food));
                } catch (IOException e) {
                    throw new RuntimeException("Unable to load food-cell.fxml", e);
                }
            }

            /**
             * Updates a pantry list cell with the supplied food item, or clears the cell when it is empty.
             * @param food the food value
             * @param empty the empty value
             */
            @Override
            protected void updateItem(Food food, boolean empty) {


                super.updateItem(food, empty);

                if (empty || food == null) {
                    setText(null);
                    setGraphic(null);
                    return;
                }

                cellController.setFood(food);

                setText(null);
                setGraphic(row);
            }
        });
    }

    /**
     * Opens the edit screen for the specified food item.
     * @param food the food value
     */
    private void openEditFood(Food food) {
        System.out.println("Editing: " + food.getName());
        openEditScene(food);
    }

    /**
     * Applies the current search text and selected category to the pantry list.
     */
    private void applyFilters() {
        String searchText = searchBar.getText().trim().toLowerCase();

        filteredPantry.setPredicate(food -> {

            if (food == null) {
                return false;
            }

            boolean matchesSearch =
                    searchText.isEmpty() ||
                    (food.getName() != null &&
                    food.getName().toLowerCase().contains(searchText));

            boolean matchesCategory = false;

            String category = food.getCategory();

            if (category == null) {
                category = "";
            }

            if (selectedCategory.equals("All")) {
                matchesCategory = true;
            }
            else if (selectedCategory.equals("Vegetable")) {
                matchesCategory = category.equalsIgnoreCase("Vegetable") ||
                category.equalsIgnoreCase("Vegetables");
            }
            else if (selectedCategory.equals("Fruit")) {
                matchesCategory = category.equalsIgnoreCase(("Fruit")) ||
                category.equalsIgnoreCase("Fruits");
            }
            else if (selectedCategory.equals("Protein")) {
                matchesCategory = category.equalsIgnoreCase("Protein") ||
                category.equalsIgnoreCase("Meat");
            }
            else if (selectedCategory.equals("Grains")) {
                matchesCategory = category.equalsIgnoreCase("Grains") ||
                        category.equalsIgnoreCase("Grain") ||
                        category.equalsIgnoreCase("Bakery");
            }
            else if (selectedCategory.equals("Dairy")) {
                matchesCategory = category.equalsIgnoreCase("Dairy");
            }
            else if (selectedCategory.equals("Misc")) {
                matchesCategory = !category.equalsIgnoreCase("Vegetables")
                        && !category.equalsIgnoreCase("Vegetable")
                        && !category.equalsIgnoreCase("Fruit")
                        && !category.equalsIgnoreCase("Fruits")
                        && !category.equalsIgnoreCase("Dairy")
                        && !category.equalsIgnoreCase("Grain")
                        && !category.equalsIgnoreCase("Grains")
                        && !category.equalsIgnoreCase("Bakery")
                        && !category.equalsIgnoreCase("Protein")
                        && !category.equalsIgnoreCase("Meat");
            }

            return matchesSearch && matchesCategory;
        });
    }

    /**
     * Applies the search text currently entered in the search field.
     */
    @FXML
    public void onSearchClick() {
        applyFilters();
    }

    /**
     * Selects the All category filter and refreshes the pantry list.
     */
    @FXML
    public void onSortDateClick() {
        if (sortAscending) {
            sortedPantry.setComparator(Comparator.comparing(Food::getExpireDate));
            sortDateButton.setText("↑");
        }
        else {
            sortedPantry.setComparator(Comparator.comparing(Food::getExpireDate).reversed());
            sortDateButton.setText("↓");
        }

        sortAscending = !sortAscending;
    }

    @FXML
    public void onAllFilterClick() {
        selectedCategory = "All";
        updateFilterHighlight(allButton);
        applyFilters();
    }

    /**
     * Selects the Vegetable category filter and refreshes the pantry list.
     */
    @FXML public void onVeggieFilterClick() {
        selectedCategory = "Vegetable";
        updateFilterHighlight(veggiesButton);
        applyFilters();
    }

    /**
     * Selects the Dairy category filter and refreshes the pantry list.
     */
    @FXML public void onDairyFilterClick() {
        selectedCategory = "Dairy";
        updateFilterHighlight(dairyButton);
        applyFilters();
    }

    /**
     * Selects the Protein category filter and refreshes the pantry list.
     */
    @FXML public void onProteinFilterClick() {
        selectedCategory = "Protein";
        updateFilterHighlight(proteinButton);
        applyFilters();
    }

    /**
     * Selects the Fruit category filter and refreshes the pantry list.
     */
    @FXML public void onFruitFilterClick() {
        selectedCategory = "Fruit";
        updateFilterHighlight(fruitButton);
        applyFilters();
    }

    /**
     * Selects the Grains category filter and refreshes the pantry list.
     */
    @FXML public void onGrainsFilterClick() {
        selectedCategory = "Grains";
        updateFilterHighlight(grainsButton);
        applyFilters();
    }

    /**
     * Selects the Misc category filter and refreshes the pantry list.
     */
    @FXML public void onMiscFilterClick() {
        selectedCategory = "Misc";
        updateFilterHighlight(miscButton);
        applyFilters();
    }

    private void updateFilterHighlight(Button selectedButton) {
        Button[] filterButtons = {
                allButton,
                veggiesButton,
                dairyButton,
                proteinButton,
                fruitButton,
                grainsButton,
                miscButton
        };

        for (Button button : filterButtons) {
            button.getStyleClass().removeAll(
                    "category-filter-active",
                    "category-filter-inactive");

            if (button == selectedButton) {
                button.getStyleClass().add("category-filter-active");
            }
            else {
                button.getStyleClass().add("category-filter-inactive");
            }
        }
    }
}

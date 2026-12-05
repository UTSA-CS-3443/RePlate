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
 * Controls the pantry screen of the RePlate application.
 * Displays food items from the shared pantry, filters items by name and
 * category, sorts items by expiration date, and provides access to the edit screen.
 */
public class PantryController extends Controller{
    /** The shared pantry manager that provides access to food items. */
    private PantryManager pm;
    /** The complete observable list of pantry items. */
    private ObservableList<Food> masterPantry;
    /** The pantry items matching the current search and category filters. */
    private FilteredList<Food> filteredPantry;
    /** The filtered pantry items in the selected sort order. */
    private SortedList<Food> sortedPantry;
    /** Indicates whether the next sort action will use ascending order. */
    private boolean sortAscending = true;
    /** The currently selected food category filter. */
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
     * Initializes the pantry screen after its FXML elements have been loaded.
     * Retrieves the shared pantry data, configures the filtered and sorted lists,
     * highlights the All category button, and creates reusable food-row cells.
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
             * @param food the food item to display in the cell
             * @param empty true if the cell is empty; false otherwise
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
     * @param food the selected food item to edit
     */
    private void openEditFood(Food food) {
        System.out.println("Editing: " + food.getName());
        openEditScene(food);
    }

    /**
     * Filters the pantry list using the current search text and selected category.
     * Food names are matched without regard to case. Only items that satisfy
     * both the search and category conditions are displayed.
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
     * Handles the search button action by applying the current search text
     * and selected category to the pantry list.
     */
    @FXML
    public void onSearchClick() {
        applyFilters();
    }

    /**
     * Sorts the pantry items by expiration date.
     * Alternates between ascending and descending order and updates the
     * arrow displayed on the sort button.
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

    /**
     * Selects the All category filter, updates the active button highlight,
     * and displays items that match the current search text in any category.
     */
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

    /**
     * Updates the CSS style classes of the category filter buttons.
     * Highlights the selected button and marks all other filter buttons as inactive.
     *
     * @param selectedButton the category button to highlight as active
     */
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

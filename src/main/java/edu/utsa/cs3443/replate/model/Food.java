package edu.utsa.cs3443.replate.model;

import java.time.LocalDate;

/**
 * Represents a food item stored in the pantry, including its quantity, category, dates, notes, and display color.
 */
public class Food implements Conversion{
    private String id;
    private String name;
    private double quantity;
    private String unit;
    private LocalDate addedDate;
    private LocalDate expireDate;
    private String notes;
    private String category;
    private String color;

    // Initialize food with set data
    /**
     * Creates a food item with all supplied attributes, including notes.
     * @param id the id value
     * @param name the name value
     * @param quantity the quantity value
     * @param unit the unit value
     * @param addedDate the addedDate value
     * @param expireDate the expireDate value
     * @param notes the notes value
     * @param category the category value
     * @param color the color value
     */
    public Food(String id, String name, double quantity, String unit, LocalDate addedDate, LocalDate expireDate, String notes, String category, String color) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.unit = unit;
        this.addedDate = addedDate;
        this.expireDate = expireDate;
        this.notes = notes;
        this.category = category;
        this.color = color;
    }

    // Initialize food with no notes
    /**
     * Creates a food item with the supplied attributes and initializes its notes to null.
     *
     * @param id the food item's unique identifier
     * @param name the food item's name
     * @param quantity the amount of food
     * @param unit the unit used for the quantity
     * @param addedDate the date the food was added
     * @param expireDate the food's expiration date
     * @param category the food category
     * @param color the food item's display color
     * @param id the id value
     * @param name the name value
     * @param quantity the quantity value
     * @param unit the unit value
     * @param addedDate the addedDate value
     * @param expireDate the expireDate value
     * @param category the category value
     * @param color the color value
     */
    public Food(String id, String name, double quantity, String unit, LocalDate addedDate, LocalDate expireDate, String category, String color) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.unit = unit;
        this.addedDate = addedDate;
        this.expireDate = expireDate;
        this.notes = null;
        this.category = category;
        this.color = color;
    }

    /**
     * Returns the unique identifier assigned to this food item.
     * @return the getId result
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the food item's name.
     * @return the getName result
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the food item's name.
     * @param name the name value
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Returns the amount of this food item.
     * @return the getQuantity result
     */
    public double getQuantity() {
        return quantity;
    }

    /**
     * Sets the amount of this food item.
     * @param quantity the quantity value
     */
    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    /**
     * Returns the unit used to measure this food item's quantity.
     * @return the getUnit result
     */
    public String getUnit() {
        return unit;
    }

    /**
     * Sets the unit used to measure this food item's quantity.
     * @param unit the unit value
     */
    public void setUnit(String unit) {
        this.unit = unit;
    }

    /**
     * Returns the date this food item was added to the pantry.
     * @return the getAddedDate result
     */
    public LocalDate getAddedDate() {
        return addedDate;
    }

    /**
     * Sets the date this food item was added to the pantry.
     * @param addedDate the addedDate value
     */
    public void setAddedDate(LocalDate addedDate) {
        this.addedDate = addedDate;
    }

    /**
     * Returns the food item's expiration date.
     * @return the getExpireDate result
     */
    public LocalDate getExpireDate() {
        return expireDate;
    }

    /**
     * Sets the food item's expiration date.
     * @param expireDate the expireDate value
     */
    public void setExpireDate(LocalDate expireDate) {
        this.expireDate = expireDate;
    }

    /**
     * Returns the notes associated with this food item, or null if no notes were supplied.
     * @return the getNotes result
     */
    public String getNotes() {
        return notes;
    }

    /**
     * Sets the notes associated with this food item.
     * @param notes the notes value
     */
    public void setNotes(String notes) {
        this.notes = notes;
    }

    /**
     * Returns the color value associated with this food item.
     * @return the getColor result
     */
    public String getColor() {
        return color;
    }

    /**
     * Sets the color value associated with this food item.
     * @param color the color value
     */
    public void setColor(String color) {
        this.color = color;
    }

    /**
     * Returns the food item's category.
     * @return the getCategory result
     */
    public String getCategory() {
        return category;
    }

    /**
     * Sets the food item's category.
     * @param category the category value
     */
    public void setCategory(String category) {
        this.category = category;
    }

    /**
     * Determines whether the food item's expiration date is before the current date.
     * @return the isExpired result
     */
    public boolean isExpired() {
        if (expireDate == null) {
            return false;
        }

        return expireDate.isBefore(LocalDate.now());
    }

    /**
     * Determines whether the food item's expiration date falls between today and seven days from today, inclusive.
     * @return the isExpiringSoon result
     */
    public boolean isExpiringSoon() {
        if (expireDate == null) {
            return false;
        }

        LocalDate today = LocalDate.now();
        LocalDate oneWeekFromNow = today.plusDays(7);

        return !expireDate.isBefore(today) && !expireDate.isAfter(oneWeekFromNow);
    }

    /**
     * Converts supported ounce, pound, or gram quantities into grams. Unsupported units return 0.0.
     * @param quantity the quantity value
     * @param unit the unit value
     * @return the convertUnitToGram result
     */
    @Override
    public double convertUnitToGram(double quantity, String unit) {

        if (unit == null) {
            return 0.0;
        }

        switch (unit.toLowerCase()) {
            case "oz":
            case "ounce":
            case "ounces":
                return quantity * 28.35;

            case "lb":
            case "pound":
            case "pounds":
                return quantity * 453.59;

            case "g":
            case "gram":
            case "grams":
                return quantity;

            default:
                return 0.0;
        }
    }
}

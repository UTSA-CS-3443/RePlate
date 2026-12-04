package edu.utsa.cs3443.replate.model;

/**
 * Defines a conversion operation for converting a quantity expressed in a supported unit into grams.
 */
public interface Conversion {
    /**
     * Converts the supplied quantity and unit into an equivalent quantity in grams.
     * @param quantity the quantity value
     * @param unit the unit value
     * @return the convertUnitToGram result
     */
    public double convertUnitToGram(double quantity, String unit);
}

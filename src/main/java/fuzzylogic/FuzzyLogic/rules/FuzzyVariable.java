package fuzzylogic.FuzzyLogic.rules;

import java.util.HashMap;
import java.util.Map;

import fuzzylogic.FuzzyLogic.core.FuzzySet;

/**
 * Represents a fuzzy variable with its associated fuzzy sets.
 * Links linguistic variables to their fuzzy set definitions.
 */
public class FuzzyVariable {
    private final String name;
    private final double minRange;
    private final double maxRange;
    private final Map<String, FuzzySet> fuzzySets;
    private final boolean isOutput;
    
    /**
     * Create a fuzzy variable.
     * @param name Variable name (e.g., "Distance", "Pressure")
     * @param minRange Minimum value of the variable's range
     * @param maxRange Maximum value of the variable's range
     * @param isOutput True if this is an output variable
     */
    public FuzzyVariable(String name, double minRange, double maxRange, boolean isOutput) {
        this.name = name;
        this.minRange = minRange;
        this.maxRange = maxRange;
        this.isOutput = isOutput;
        this.fuzzySets = new HashMap<>();
    }
    
    /**
     * Add a fuzzy set to this variable.
     * @param fuzzySet The fuzzy set to add
     */
    public void addFuzzySet(FuzzySet fuzzySet) {
        fuzzySets.put(fuzzySet.getLabel(), fuzzySet);
    }
    
    /**
     * Get a fuzzy set by its label.
     * @param label The linguistic label
     * @return The fuzzy set or null if not found
     */
    public FuzzySet getFuzzySet(String label) {
        return fuzzySets.get(label);
    }
    
    /**
     * Get all fuzzy sets for this variable.
     * @return Map of label to fuzzy set
     */
    public Map<String, FuzzySet> getFuzzySets() {
        return new HashMap<>(fuzzySets);
    }
    
    /**
     * Get the variable name.
     * @return Variable name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Get minimum range value.
     * @return Minimum range
     */
    public double getMinRange() {
        return minRange;
    }
    
    /**
     * Get maximum range value.
     * @return Maximum range
     */
    public double getMaxRange() {
        return maxRange;
    }
    
    /**
     * Check if this is an output variable.
     * @return True if output variable
     */
    public boolean isOutput() {
        return isOutput;
    }
    
    /**
     * Fuzzify a crisp value - get membership degrees for all fuzzy sets.
     * @param value The crisp value
     * @return Map of label to membership degree
     */
    public Map<String, Double> fuzzify(double value) {
        Map<String, Double> memberships = new HashMap<>();
        for (Map.Entry<String, FuzzySet> entry : fuzzySets.entrySet()) {
            memberships.put(entry.getKey(), entry.getValue().getMembership(value));
        }
        return memberships;
    }
    
    @Override
    public String toString() {
        return "FuzzyVariable{" + name + " [" + minRange + ", " + maxRange + "]}";
    }
}


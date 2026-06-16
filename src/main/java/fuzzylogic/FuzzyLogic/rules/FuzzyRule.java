package fuzzylogic.FuzzyLogic.rules;

import java.util.HashMap;
import java.util.Map;

import fuzzylogic.FuzzyLogic.core.FuzzySet;

/**
 * Represents a single fuzzy rule.
 * Format: IF antecedent THEN consequent
 */
public class FuzzyRule {
    private final String name;
    private final Map<String, FuzzySet> antecedents; // variable name -> fuzzy set
    private final Map<String, FuzzySet> consequents; // variable name -> fuzzy set
    private double weight;
    
    /**
     * Create a fuzzy rule with a name.
     * @param name Rule name/identifier
     */
    public FuzzyRule(String name) {
        this.name = name;
        this.antecedents = new HashMap<>();
        this.consequents = new HashMap<>();
        this.weight = 1.0;
    }
    
    /**
     * Add an antecedent condition.
     * @param variableName Variable name
     * @param fuzzySet Fuzzy set for this variable
     */
    public void addAntecedent(String variableName, FuzzySet fuzzySet) {
        antecedents.put(variableName, fuzzySet);
    }
    
    /**
     * Add a consequent result.
     * @param variableName Variable name
     * @param fuzzySet Fuzzy set for this variable
     */
    public void addConsequent(String variableName, FuzzySet fuzzySet) {
        consequents.put(variableName, fuzzySet);
    }
    
    /**
     * Set the rule weight.
     * @param weight Weight value [0, 1]
     */
    public void setWeight(double weight) {
        this.weight = weight;
    }
    
    /**
     * Get the rule name.
     * @return Rule name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Get antecedents.
     * @return Map of variable name to fuzzy set
     */
    public Map<String, FuzzySet> getAntecedents() {
        return new HashMap<>(antecedents);
    }
    
    /**
     * Get consequents.
     * @return Map of variable name to fuzzy set
     */
    public Map<String, FuzzySet> getConsequents() {
        return new HashMap<>(consequents);
    }
    
    /**
     * Get rule weight.
     * @return Weight value
     */
    public double getWeight() {
        return weight;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Rule ").append(name).append(": IF ");
        
        boolean first = true;
        for (Map.Entry<String, FuzzySet> entry : antecedents.entrySet()) {
            if (!first) sb.append(" AND ");
            sb.append(entry.getKey()).append(" is ").append(entry.getValue().getLabel());
            first = false;
        }
        
        sb.append(" THEN ");
        first = true;
        for (Map.Entry<String, FuzzySet> entry : consequents.entrySet()) {
            if (!first) sb.append(" AND ");
            sb.append(entry.getKey()).append(" is ").append(entry.getValue().getLabel());
            first = false;
        }
        
        return sb.toString();
    }
}


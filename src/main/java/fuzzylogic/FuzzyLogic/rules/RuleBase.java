package fuzzylogic.FuzzyLogic.rules;

import java.util.ArrayList;
import java.util.List;

/**
 * Container for fuzzy rules.
 * Stores and manages the rule base for fuzzy inference.
 */
public class RuleBase {
    private final List<FuzzyRule> rules;
    private final String name;
    
    /**
     * Create a rule base with a name.
     * @param name Rule base name
     */
    public RuleBase(String name) {
        this.name = name;
        this.rules = new ArrayList<>();
    }
    
    /**
     * Add a rule to the rule base.
     * @param rule The fuzzy rule to add
     */
    public void addRule(FuzzyRule rule) {
        rules.add(rule);
    }
    
    /**
     * Remove a rule from the rule base.
     * @param rule The fuzzy rule to remove
     * @return True if removed successfully
     */
    public boolean removeRule(FuzzyRule rule) {
        return rules.remove(rule);
    }
    
    /**
     * Get all rules in the rule base.
     * @return List of fuzzy rules
     */
    public List<FuzzyRule> getRules() {
        return new ArrayList<>(rules);
    }
    
    /**
     * Get the number of rules.
     * @return Number of rules
     */
    public int size() {
        return rules.size();
    }
    
    /**
     * Get rule base name.
     * @return Name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Clear all rules.
     */
    public void clear() {
        rules.clear();
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("RuleBase: ").append(name).append("\n");
        sb.append("Rules: ").append(rules.size()).append("\n");
        for (FuzzyRule rule : rules) {
            sb.append("  ").append(rule.toString()).append("\n");
        }
        return sb.toString();
    }
}


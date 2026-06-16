package fuzzylogic.FuzzyLogic.rules;

import fuzzylogic.FuzzyLogic.core.FuzzySet;

/**
 * Helper class for creating and editing fuzzy rules.
 * Provides a fluent API for rule construction.
 */
public class RuleEditor {
    private FuzzyRule currentRule;
    
    /**
     * Create a rule editor.
     */
    public RuleEditor() {
        this.currentRule = null;
    }
    
    /**
     * Start creating a new rule.
     * @param ruleName Name of the rule
     * @return This editor for chaining
     */
    public RuleEditor createRule(String ruleName) {
        this.currentRule = new FuzzyRule(ruleName);
        return this;
    }
    
    /**
     * Add an antecedent to the current rule.
     * @param variableName Variable name
     * @param fuzzySet Fuzzy set
     * @return This editor for chaining
     */
    public RuleEditor addAntecedent(String variableName, FuzzySet fuzzySet) {
        if (currentRule == null) {
            throw new IllegalStateException("No rule being edited. Call createRule() first.");
        }
        currentRule.addAntecedent(variableName, fuzzySet);
        return this;
    }
    
    /**
     * Add a consequent to the current rule.
     * @param variableName Variable name
     * @param fuzzySet Fuzzy set
     * @return This editor for chaining
     */
    public RuleEditor addConsequent(String variableName, FuzzySet fuzzySet) {
        if (currentRule == null) {
            throw new IllegalStateException("No rule being edited. Call createRule() first.");
        }
        currentRule.addConsequent(variableName, fuzzySet);
        return this;
    }
    
    /**
     * Set the weight of the current rule.
     * @param weight Weight value [0, 1]
     * @return This editor for chaining
     */
    public RuleEditor setWeight(double weight) {
        if (currentRule == null) {
            throw new IllegalStateException("No rule being edited. Call createRule() first.");
        }
        currentRule.setWeight(weight);
        return this;
    }
    
    /**
     * Build and return the current rule.
     * @return The constructed fuzzy rule
     */
    public FuzzyRule build() {
        if (currentRule == null) {
            throw new IllegalStateException("No rule being edited. Call createRule() first.");
        }
        FuzzyRule rule = currentRule;
        currentRule = null;
        return rule;
    }
    
    /**
     * Helper method to create a complete rule in one call.
     * @param ruleName Rule name
     * @return New fuzzy rule
     */
    public static FuzzyRule newRule(String ruleName) {
        return new FuzzyRule(ruleName);
    }
}


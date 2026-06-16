package fuzzylogic.FuzzyLogic.engine;

import java.util.Map;

import fuzzylogic.FuzzyLogic.rules.RuleBase;

/**
 * Base interface for fuzzy inference engines.
 * Defines the contract for evaluating fuzzy rules.
 */
public interface InferenceEngine {
    /**
     * Perform inference using the rule base and inputs.
     * @param ruleBase The fuzzy rule base
     * @param inputs Map of variable name to crisp input value
     * @return Map of output variable name to crisp output value
     */
    Map<String, Double> infer(RuleBase ruleBase, Map<String, Double> inputs);
    
    /**
     * Get the name of this inference engine.
     * @return Engine name
     */
    String getName();
}


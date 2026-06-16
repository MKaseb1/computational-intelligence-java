package fuzzylogic.FuzzyLogic.system;

import java.util.HashMap;
import java.util.Map;

import fuzzylogic.FuzzyLogic.engine.InferenceEngine;
import fuzzylogic.FuzzyLogic.rules.FuzzyVariable;
import fuzzylogic.FuzzyLogic.rules.RuleBase;

/**
 * Abstract base class for fuzzy logic systems.
 * Manages variables, rule base, and inference engine.
 */
public abstract class FuzzySystem {
    protected final Map<String, FuzzyVariable> inputVariables;
    protected final Map<String, FuzzyVariable> outputVariables;
    protected RuleBase ruleBase;
    protected InferenceEngine inferenceEngine;
    protected final String name;
    
    /**
     * Create a fuzzy system with a name.
     * @param name System name
     */
    public FuzzySystem(String name) {
        this.name = name;
        this.inputVariables = new HashMap<>();
        this.outputVariables = new HashMap<>();
    }
    
    /**
     * Add an input variable.
     * @param variable The input fuzzy variable
     */
    public void addInputVariable(FuzzyVariable variable) {
        inputVariables.put(variable.getName(), variable);
    }
    
    /**
     * Add an output variable.
     * @param variable The output fuzzy variable
     */
    public void addOutputVariable(FuzzyVariable variable) {
        outputVariables.put(variable.getName(), variable);
    }
    
    /**
     * Set the rule base.
     * @param ruleBase The fuzzy rule base
     */
    public void setRuleBase(RuleBase ruleBase) {
        this.ruleBase = ruleBase;
    }
    
    /**
     * Set the inference engine.
     * @param inferenceEngine The inference engine to use
     */
    public void setInferenceEngine(InferenceEngine inferenceEngine) {
        this.inferenceEngine = inferenceEngine;
    }
    
    /**
     * Get input variable by name.
     * @param name Variable name
     * @return The fuzzy variable or null
     */
    public FuzzyVariable getInputVariable(String name) {
        return inputVariables.get(name);
    }
    
    /**
     * Get output variable by name.
     * @param name Variable name
     * @return The fuzzy variable or null
     */
    public FuzzyVariable getOutputVariable(String name) {
        return outputVariables.get(name);
    }
    
    /**
     * Perform inference with given inputs.
     * @param inputs Map of variable name to crisp value
     * @return Map of output variable name to crisp value
     */
    public Map<String, Double> evaluate(Map<String, Double> inputs) {
        if (ruleBase == null) {
            throw new IllegalStateException("Rule base not set");
        }
        if (inferenceEngine == null) {
            throw new IllegalStateException("Inference engine not set");
        }
        
        // Validate inputs
        for (String inputName : inputVariables.keySet()) {
            if (!inputs.containsKey(inputName)) {
                throw new IllegalArgumentException("Missing input: " + inputName);
            }
        }
        
        return inferenceEngine.infer(ruleBase, inputs);
    }
    
    /**
     * Get system name.
     * @return System name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Initialize the fuzzy system (to be implemented by subclasses).
     */
    public abstract void initialize();
    
    /**
     * Get a description of the system (to be implemented by subclasses).
     * @return System description
     */
    public abstract String getDescription();
}


package fuzzylogic.FuzzyLogic.engine;

import java.util.HashMap;
import java.util.Map;

import fuzzylogic.FuzzyLogic.core.FuzzySet;
import fuzzylogic.FuzzyLogic.defuzzification.CentroidDefuzzifier;
import fuzzylogic.FuzzyLogic.defuzzification.Defuzzifier;
import fuzzylogic.FuzzyLogic.operators.AndOperator;
import fuzzylogic.FuzzyLogic.operators.MinAnd;
import fuzzylogic.FuzzyLogic.rules.FuzzyRule;
import fuzzylogic.FuzzyLogic.rules.RuleBase;

/**
 * Mamdani fuzzy inference engine.
 * Uses min-max inference with defuzzification.
 */
public class MamdaniEngine implements InferenceEngine {
    private final AndOperator andOperator;
    private final Defuzzifier defuzzifier;
    
    /**
     * Create Mamdani engine with default operators.
     */
    public MamdaniEngine() {
        this(new MinAnd(), new CentroidDefuzzifier());
    }
    
    /**
     * Create Mamdani engine with custom operators.
     * @param andOperator AND operator for rule evaluation
     * @param defuzzifier Defuzzification method
     */
    public MamdaniEngine(AndOperator andOperator, Defuzzifier defuzzifier) {
        this.andOperator = andOperator;
        this.defuzzifier = defuzzifier;
    }
    
    @Override
    public Map<String, Double> infer(RuleBase ruleBase, Map<String, Double> inputs) {
        Map<String, Map<FuzzySet, Double>> outputActivations = new HashMap<>();
        
        // Evaluate each rule
        for (FuzzyRule rule : ruleBase.getRules()) {
            // Calculate antecedent firing strength
            double firingStrength = evaluateAntecedents(rule, inputs);
            
            // Apply to consequents
            for (Map.Entry<String, FuzzySet> consequent : rule.getConsequents().entrySet()) {
                String outputVar = consequent.getKey();
                FuzzySet outputSet = consequent.getValue();
                
                // Aggregate activations for this output variable
                outputActivations.putIfAbsent(outputVar, new HashMap<>());
                Map<FuzzySet, Double> activations = outputActivations.get(outputVar);
                
                // Use max aggregation (accumulate highest activation per fuzzy set)
                double currentActivation = activations.getOrDefault(outputSet, 0.0);
                activations.put(outputSet, Math.max(currentActivation, firingStrength));
            }
        }
        
        // Defuzzify each output variable
        Map<String, Double> outputs = new HashMap<>();
        for (Map.Entry<String, Map<FuzzySet, Double>> entry : outputActivations.entrySet()) {
            String outputVar = entry.getKey();
            Map<FuzzySet, Double> activations = entry.getValue();
            
            // Determine output range from the fuzzy sets' support
            double minRange = getMinOutputRange(activations);
            double maxRange = getMaxOutputRange(activations);

            double crispOutput = defuzzifier.defuzzify(activations, minRange, maxRange);
            outputs.put(outputVar, crispOutput);
        }
        
        return outputs;
    }

    /**
     * Get minimum output range from fuzzy sets.
     * @param fuzzySets Map of fuzzy sets to activation degrees
     * @return Minimum range value
     */
    private double getMinOutputRange(Map<FuzzySet, Double> fuzzySets) {
        if (fuzzySets.isEmpty()) {
            throw new IllegalStateException("Cannot determine output range: no fuzzy sets available");
        }

        double min = Double.POSITIVE_INFINITY;
        for (FuzzySet fs : fuzzySets.keySet()) {
            min = Math.min(min, fs.getMinSupport());
        }

        if (min == Double.POSITIVE_INFINITY) {
            throw new IllegalStateException("Cannot determine minimum output range from fuzzy sets");
        }

        return min;
    }

    /**
     * Get maximum output range from fuzzy sets.
     * @param fuzzySets Map of fuzzy sets to activation degrees
     * @return Maximum range value
     */
    private double getMaxOutputRange(Map<FuzzySet, Double> fuzzySets) {
        if (fuzzySets.isEmpty()) {
            throw new IllegalStateException("Cannot determine output range: no fuzzy sets available");
        }

        double max = Double.NEGATIVE_INFINITY;
        for (FuzzySet fs : fuzzySets.keySet()) {
            max = Math.max(max, fs.getMaxSupport());
        }

        if (max == Double.NEGATIVE_INFINITY) {
            throw new IllegalStateException("Cannot determine maximum output range from fuzzy sets");
        }

        return max;
    }

    /**
     * Evaluate the antecedents of a rule.
     * @param rule The fuzzy rule
     * @param inputs Input values
     * @return Firing strength [0, 1]
     */
    private double evaluateAntecedents(FuzzyRule rule, Map<String, Double> inputs) {
        double firingStrength = 1.0;
        
        for (Map.Entry<String, FuzzySet> antecedent : rule.getAntecedents().entrySet()) {
            String variableName = antecedent.getKey();
            FuzzySet fuzzySet = antecedent.getValue();
            
            Double inputValue = inputs.get(variableName);
            if (inputValue == null) {
                throw new IllegalArgumentException("Missing input for variable: " + variableName);
            }
            
            double membership = fuzzySet.getMembership(inputValue);
            firingStrength = andOperator.apply(firingStrength, membership);
        }
        
        return firingStrength * rule.getWeight();
    }
    
    @Override
    public String getName() {
        return "Mamdani";
    }
}


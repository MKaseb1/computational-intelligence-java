package fuzzylogic.FuzzyLogic.engine;

import java.util.HashMap;
import java.util.Map;

import fuzzylogic.FuzzyLogic.core.FuzzySet;
import fuzzylogic.FuzzyLogic.operators.AndOperator;
import fuzzylogic.FuzzyLogic.operators.MinAnd;
import fuzzylogic.FuzzyLogic.rules.FuzzyRule;
import fuzzylogic.FuzzyLogic.rules.RuleBase;

/**
 * Sugeno fuzzy inference engine.
 * Uses weighted average for defuzzification (TSK model).
 */
public class SugenoEngine implements InferenceEngine {
    private final AndOperator andOperator;
    
    /**
     * Create Sugeno engine with default operators.
     */
    public SugenoEngine() {
        this(new MinAnd());
    }
    
    /**
     * Create Sugeno engine with custom operators.
     * @param andOperator AND operator for rule evaluation
     */
    public SugenoEngine(AndOperator andOperator) {
        this.andOperator = andOperator;
    }
    
    @Override
    public Map<String, Double> infer(RuleBase ruleBase, Map<String, Double> inputs) {
        Map<String, Double> weightedSums = new HashMap<>();
        Map<String, Double> totalWeights = new HashMap<>();
        
        // Evaluate each rule
        for (FuzzyRule rule : ruleBase.getRules()) {
            // Calculate antecedent firing strength
            double firingStrength = evaluateAntecedents(rule, inputs);
            
            // Apply to consequents (in Sugeno, consequents are crisp values or functions)
            for (Map.Entry<String, FuzzySet> consequent : rule.getConsequents().entrySet()) {
                String outputVar = consequent.getKey();
                
                // For simplified Sugeno, use the peak of the fuzzy set as the consequent value
                // In a full TSK implementation, this would be a function
                double consequentValue = getConsequentValue(consequent.getValue());
                
                // Accumulate weighted sum
                weightedSums.put(outputVar, 
                    weightedSums.getOrDefault(outputVar, 0.0) + firingStrength * consequentValue);
                totalWeights.put(outputVar, 
                    totalWeights.getOrDefault(outputVar, 0.0) + firingStrength);
            }
        }
        
        // Calculate final outputs using weighted average
        Map<String, Double> outputs = new HashMap<>();
        for (String outputVar : weightedSums.keySet()) {
            double weightedSum = weightedSums.get(outputVar);
            double totalWeight = totalWeights.get(outputVar);
            
            if (totalWeight > 0) {
                outputs.put(outputVar, weightedSum / totalWeight);
            } else {
                outputs.put(outputVar, 0.0); // Default value
            }
        }
        
        return outputs;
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
    
    /**
     * Get the consequent value from a fuzzy set.
     * For standard membership functions, returns the peak value (centroid).
     * @param fuzzySet The consequent fuzzy set
     * @return Consequent crisp value
     */
    private double getConsequentValue(FuzzySet fuzzySet) {
        // Extract the peak value from the membership function
        fuzzylogic.FuzzyLogic.core.MembershipFunction mf = fuzzySet.getMembershipFunction();

        // Check for specific membership function types
        if (mf instanceof fuzzylogic.FuzzyLogic.core.TriangularMF) {
            fuzzylogic.FuzzyLogic.core.TriangularMF tmf = (fuzzylogic.FuzzyLogic.core.TriangularMF) mf;
            return tmf.getB(); // Return peak value
        } else if (mf instanceof fuzzylogic.FuzzyLogic.core.TrapezoidalMF) {
            fuzzylogic.FuzzyLogic.core.TrapezoidalMF tzmf = (fuzzylogic.FuzzyLogic.core.TrapezoidalMF) mf;
            return (tzmf.getB() + tzmf.getC()) / 2.0; // Return center of plateau
        } else {
            // For unknown membership functions, search for maximum
            return findPeakValue(mf, fuzzySet.getMinSupport(), fuzzySet.getMaxSupport());
        }
    }

    /**
     * Find the peak value of a membership function by sampling.
     * @param mf Membership function
     * @param minRange Minimum range
     * @param maxRange Maximum range
     * @return Value with maximum membership
     */
    private double findPeakValue(fuzzylogic.FuzzyLogic.core.MembershipFunction mf,
                                  double minRange, double maxRange) {
        int samples = 100;
        double step = (maxRange - minRange) / samples;
        double maxMembership = 0.0;
        double peakValue = (minRange + maxRange) / 2.0;

        for (int i = 0; i <= samples; i++) {
            double x = minRange + i * step;
            double membership = mf.getMembership(x);
            if (membership > maxMembership) {
                maxMembership = membership;
                peakValue = x;
            }
        }

        return peakValue;
    }
    
    @Override
    public String getName() {
        return "Sugeno";
    }
}


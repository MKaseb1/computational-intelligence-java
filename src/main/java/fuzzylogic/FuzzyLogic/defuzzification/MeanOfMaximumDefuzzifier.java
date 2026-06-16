package fuzzylogic.FuzzyLogic.defuzzification;

import java.util.Map;

import fuzzylogic.FuzzyLogic.core.FuzzySet;

/**
 * Mean of Maximum defuzzification method.
 * Returns the average of the values with maximum membership.
 */
public class MeanOfMaximumDefuzzifier implements Defuzzifier {
    private final int samples;
    
    /**
     * Create MOM defuzzifier with default sampling.
     */
    public MeanOfMaximumDefuzzifier() {
        this(1000); // Default 1000 samples
    }
    
    /**
     * Create MOM defuzzifier with specified sampling.
     * @param samples Number of samples for discretization
     */
    public MeanOfMaximumDefuzzifier(int samples) {
        this.samples = samples;
    }
    
    @Override
    public double defuzzify(Map<FuzzySet, Double> fuzzySets, double minRange, double maxRange) {
        if (fuzzySets.isEmpty()) {
            return (minRange + maxRange) / 2.0; // Default to midpoint
        }
        
        double step = (maxRange - minRange) / samples;
        double maxMembership = 0.0;
        double sumOfMaxPoints = 0.0;
        int countOfMaxPoints = 0;
        
        // First pass: find maximum membership
        for (int i = 0; i <= samples; i++) {
            double x = minRange + i * step;
            double mu = getAggregatedMembership(x, fuzzySets);
            
            if (mu > maxMembership) {
                maxMembership = mu;
            }
        }
        
        // Second pass: collect all points with maximum membership
        for (int i = 0; i <= samples; i++) {
            double x = minRange + i * step;
            double mu = getAggregatedMembership(x, fuzzySets);
            
            if (Math.abs(mu - maxMembership) < 1e-9) { // Essentially equal
                sumOfMaxPoints += x;
                countOfMaxPoints++;
            }
        }
        
        if (countOfMaxPoints == 0) {
            return (minRange + maxRange) / 2.0; // Default to midpoint
        }
        
        return sumOfMaxPoints / countOfMaxPoints;
    }
    
    /**
     * Get the aggregated membership at a point (using max).
     * @param x The point to evaluate
     * @param fuzzySets Map of fuzzy sets to activation degrees
     * @return Aggregated membership value
     */
    private double getAggregatedMembership(double x, Map<FuzzySet, Double> fuzzySets) {
        double maxMembership = 0.0;
        
        for (Map.Entry<FuzzySet, Double> entry : fuzzySets.entrySet()) {
            FuzzySet fuzzySet = entry.getKey();
            double activation = entry.getValue();
            
            // Clipped membership (min of activation and membership function)
            double membership = Math.min(activation, fuzzySet.getMembership(x));
            maxMembership = Math.max(maxMembership, membership);
        }
        
        return maxMembership;
    }
    
    @Override
    public String getName() {
        return "MeanOfMaximum";
    }
}


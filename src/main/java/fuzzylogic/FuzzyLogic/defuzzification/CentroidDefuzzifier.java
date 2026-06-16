package fuzzylogic.FuzzyLogic.defuzzification;

import java.util.Map;

import fuzzylogic.FuzzyLogic.core.FuzzySet;

/**
 * Centroid (Center of Area/Gravity) defuzzification method.
 * Computes the center of area under the aggregated fuzzy set.
 * Formula: COA = Σ(x * μ(x)) / Σ(μ(x))
 */
public class CentroidDefuzzifier implements Defuzzifier {
    private final int samples;

    /**
     * Create centroid defuzzifier with default sampling.
     */
    public CentroidDefuzzifier() {
        this(1000); // Default 1000 samples
    }

    /**
     * Create centroid defuzzifier with specified sampling.
     * @param samples Number of samples for discretization
     */
    public CentroidDefuzzifier(int samples) {
        this.samples = samples;
    }

    @Override
    public double defuzzify(Map<FuzzySet, Double> fuzzySets, double minRange, double maxRange) {
        if (fuzzySets.isEmpty()) {
            return (minRange + maxRange) / 2.0; // Default to midpoint
        }

        double step = (maxRange - minRange) / samples;
        double numerator = 0.0;
        double denominator = 0.0;

        // Sample the output space
        for (int i = 0; i <= samples; i++) {
            double x = minRange + i * step;
            double mu = getAggregatedMembership(x, fuzzySets);

            numerator += x * mu;
            denominator += mu;
        }

        if (denominator == 0.0) {
            return (minRange + maxRange) / 2.0; // Default to midpoint
        }

        return numerator / denominator;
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
        return "Centroid";
    }
}


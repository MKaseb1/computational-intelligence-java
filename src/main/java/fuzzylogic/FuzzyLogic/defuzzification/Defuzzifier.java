package fuzzylogic.FuzzyLogic.defuzzification;

import java.util.Map;

import fuzzylogic.FuzzyLogic.core.FuzzySet;

/**
 * Base interface for defuzzification methods.
 * Converts fuzzy output to crisp value.
 */
public interface Defuzzifier {
    /**
     * Defuzzify a fuzzy output to a crisp value.
     * @param fuzzySets Map of fuzzy sets to their activation degrees
     * @param minRange Minimum output range
     * @param maxRange Maximum output range
     * @return Crisp output value
     */
    double defuzzify(Map<FuzzySet, Double> fuzzySets, double minRange, double maxRange);
    
    /**
     * Get the name of this defuzzification method.
     * @return Method name
     */
    String getName();
}


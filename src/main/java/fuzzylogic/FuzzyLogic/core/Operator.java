package fuzzylogic.FuzzyLogic.core;

/**
 * Base interface for fuzzy operators (S-norms/T-conorms).
 */
public interface Operator {
    /**
     * Compute the operation on two membership values.
     * 
     * @param a First membership value [0, 1]
     * @param b Second membership value [0, 1]
     * @return Result of operation [0, 1]
     */
    double apply(double a, double b);
}

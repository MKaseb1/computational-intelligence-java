package fuzzylogic.FuzzyLogic.operators;

/**
 * Maximum OR operator (Standard S-norm).
 * Computes: max(a, b)
 */
public class MaxOr implements OrOperator {
    
    @Override
    public double apply(double a, double b) {
        return Math.max(a, b);
    }
    
    @Override
    public String getName() {
        return "Max OR";
    }
}


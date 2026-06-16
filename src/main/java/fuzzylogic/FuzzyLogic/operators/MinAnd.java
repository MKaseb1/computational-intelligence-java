package fuzzylogic.FuzzyLogic.operators;

/**
 * Minimum AND operator (Standard T-norm).
 * Computes: min(a, b)
 */
public class MinAnd implements AndOperator {
    
    @Override
    public double apply(double a, double b) {
        return Math.min(a, b);
    }
    
    @Override
    public String getName() {
        return "Min AND";
    }
}


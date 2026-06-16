package fuzzylogic.FuzzyLogic.operators;

/**
 * Product AND operator (Algebraic product T-norm).
 * Computes: a * b
 */
public class ProductAnd implements AndOperator {
    
    @Override
    public double apply(double a, double b) {
        return a * b;
    }
    
    @Override
    public String getName() {
        return "Product AND";
    }
}


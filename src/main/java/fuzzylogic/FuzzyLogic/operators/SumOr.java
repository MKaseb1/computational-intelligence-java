package fuzzylogic.FuzzyLogic.operators;

/**
 * Sum OR operator (Algebraic sum S-norm).
 * Computes: a + b - a*b
 */
public class SumOr implements OrOperator {
    
    @Override
    public double apply(double a, double b) {
        return a + b - (a * b);
    }
    
    @Override
    public String getName() {
        return "Sum OR";
    }
}


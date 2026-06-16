package fuzzylogic.FuzzyLogic.core;

/**
 * Triangular Membership Function implementation.
 * Defined by three points: {a, b, c} where:
 * - a: left base point (membership = 0)
 * - b: peak point (membership = 1)
 * - c: right base point (membership = 0)
 */
public class TriangularMF implements MembershipFunction {
    private final double a; // left point
    private final double b; // peak
    private final double c; // right point
    private final String name;
    
    /**
     * Create a triangular membership function.
     * @param a Left base point
     * @param b Peak point
     * @param c Right base point
     */
    public TriangularMF(double a, double b, double c) {
        this(a, b, c, "Triangular");
    }
    
    /**
     * Create a named triangular membership function.
     * @param a Left base point
     * @param b Peak point
     * @param c Right base point
     * @param name Name of the function
     */
    public TriangularMF(double a, double b, double c, String name) {
        if (!(a <= b && b <= c)) {
            throw new IllegalArgumentException("Points must satisfy: a <= b <= c");
        }
        this.a = a;
        this.b = b;
        this.c = c;
        this.name = name;
    }
    
    @Override
    public double getMembership(double x) {
        if (x < a || x > c) {
            return 0.0;
        } else if (x == b) {
            return 1.0;
        } else if (x == a || x == c) {
            return 0.0;
        } else if (x > a && x < b) {
            return (x - a) / (b - a);
        } else { // x > b && x < c
            return (c - x) / (c - b);
        }

    }
    
    @Override
    public double getMinSupport() {
        return a;
    }
    
    @Override
    public double getMaxSupport() {
        return c;
    }
    
    @Override
    public String getName() {
        return name;
    }
    
    public double getA() { return a; }
    public double getB() { return b; }
    public double getC() { return c; }
}


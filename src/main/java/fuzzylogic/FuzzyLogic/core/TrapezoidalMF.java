package fuzzylogic.FuzzyLogic.core;

/**
 * Trapezoidal Membership Function implementation.
 * Defined by four points: {a, b, c, d} where:
 * - a: left base point (membership = 0)
 * - b: left peak point (membership = 1)
 * - c: right peak point (membership = 1)
 * - d: right base point (membership = 0)
 */
public class TrapezoidalMF implements MembershipFunction {
    private final double a; // left base
    private final double b; // left peak
    private final double c; // right peak
    private final double d; // right base
    private final String name;
    
    /**
     * Create a trapezoidal membership function.
     * @param a Left base point
     * @param b Left peak point
     * @param c Right peak point
     * @param d Right base point
     */
    public TrapezoidalMF(double a, double b, double c, double d) {
        this(a, b, c, d, "Trapezoidal");
    }
    
    /**
     * Create a named trapezoidal membership function.
     * @param a Left base point
     * @param b Left peak point
     * @param c Right peak point
     * @param d Right base point
     * @param name Name of the function
     */
    public TrapezoidalMF(double a, double b, double c, double d, String name) {
        if (!(a <= b && b <= c && c <= d)) {
            throw new IllegalArgumentException("Points must satisfy: a <= b <= c <= d");
        }
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.name = name;
    }
    
    @Override
    public double getMembership(double x) {
        if (x < a || x > d) {
            return 0.0;
        } else if (x >= b && x <= c) {
            return 1.0;
        } else if (x >= a && x < b) {
            return (x - a) / (b - a);
        } else if (x > c && x <= d) {
            return (d - x) / (d - c);
        }
        return 0.0;
    }
    
    @Override
    public double getMinSupport() {
        return a;
    }
    
    @Override
    public double getMaxSupport() {
        return d;
    }
    
    @Override
    public String getName() {
        return name;
    }
    
    public double getA() { return a; }
    public double getB() { return b; }
    public double getC() { return c; }
    public double getD() { return d; }
}


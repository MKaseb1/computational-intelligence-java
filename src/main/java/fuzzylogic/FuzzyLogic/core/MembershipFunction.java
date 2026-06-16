package fuzzylogic.FuzzyLogic.core;

/**
 * Base interface for all membership functions.
 * Defines the contract for computing membership degree of a value.
 */
public interface MembershipFunction {
    /**
     * Calculate the membership degree for a given value.
     * @param x The input value
     * @return Membership degree in range [0, 1]
     */
    double getMembership(double x);
    
    /**
     * Get the minimum value of the support (where membership > 0).
     * @return Minimum support value
     */
    double getMinSupport();
    
    /**
     * Get the maximum value of the support (where membership > 0).
     * @return Maximum support value
     */
    double getMaxSupport();
    
    /**
     * Get a descriptive name for this membership function.
     * @return Name of the membership function
     */
    String getName();
}


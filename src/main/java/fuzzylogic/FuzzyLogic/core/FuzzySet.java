package fuzzylogic.FuzzyLogic.core;

import java.util.HashMap;
import java.util.Map;

/**
 * Represents a fuzzy set with linguistic label and membership function.
 * A fuzzy set maps crisp values to membership degrees.
 */
public class FuzzySet {
    private final String label;
    private final MembershipFunction membershipFunction;
    private final Map<String, Object> metadata;
    
    /**
     * Create a fuzzy set with a label and membership function.
     * @param label Linguistic label (e.g., "Low", "High")
     * @param membershipFunction The membership function
     */
    public FuzzySet(String label, MembershipFunction membershipFunction) {
        this.label = label;
        this.membershipFunction = membershipFunction;
        this.metadata = new HashMap<>();
    }
    
    /**
     * Get the membership degree for a crisp value.
     * @param value The crisp input value
     * @return Membership degree [0, 1]
     */
    public double getMembership(double value) {
        return membershipFunction.getMembership(value);
    }
    
    /**
     * Get the linguistic label of this fuzzy set.
     * @return Label string
     */
    public String getLabel() {
        return label;
    }
    
    /**
     * Get the membership function.
     * @return Membership function
     */
    public MembershipFunction getMembershipFunction() {
        return membershipFunction;
    }
    
    /**
     * Get minimum support value.
     * @return Minimum value where membership > 0
     */
    public double getMinSupport() {
        return membershipFunction.getMinSupport();
    }
    
    /**
     * Get maximum support value.
     * @return Maximum value where membership > 0
     */
    public double getMaxSupport() {
        return membershipFunction.getMaxSupport();
    }
    
    /**
     * Add metadata to this fuzzy set.
     * @param key Metadata key
     * @param value Metadata value
     */
    public void setMetadata(String key, Object value) {
        metadata.put(key, value);
    }
    
    /**
     * Get metadata value.
     * @param key Metadata key
     * @return Metadata value or null
     */
    public Object getMetadata(String key) {
        return metadata.get(key);
    }
    
    @Override
    public String toString() {
        return "FuzzySet{" + label + "}";
    }
}


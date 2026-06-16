package fuzzylogic.FuzzyLogic.operators;

import fuzzylogic.FuzzyLogic.core.Operator;

/**
 * Base interface for fuzzy AND operators (T-norms).
 * Implements conjunction in fuzzy logic.
 */
public interface AndOperator extends Operator {

    /**
     * Get the name of this AND operator.
     * @return Operator name
     */
    String getName();
}


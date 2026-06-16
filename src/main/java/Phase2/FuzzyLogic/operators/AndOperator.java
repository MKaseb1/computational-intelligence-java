package Phase2.FuzzyLogic.operators;

import Phase2.FuzzyLogic.core.Operator;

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


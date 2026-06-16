package fuzzylogic.FuzzyLogic.operators;

import fuzzylogic.FuzzyLogic.core.Operator;

/**
 * class for fuzzy OR operators (S-norms/T-conorms).
 * Implements disjunction in fuzzy logic.
 */
public interface OrOperator extends Operator {
    /**
     * Get the name of this OR operator.
     * @return Operator name
     */
    String getName();
}


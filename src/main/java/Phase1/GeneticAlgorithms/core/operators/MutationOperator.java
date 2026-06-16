package Phase1.GeneticAlgorithms.core.operators;

import Phase1.GeneticAlgorithms.core.Chromosome;
import Phase1.GeneticAlgorithms.engine.GAEngineConfig;

/**
 * Strategy interface for mutation operators.
 * @param <T> The type of the genes in the chromosome.
 */
public interface MutationOperator<T> {
    void mutate(Chromosome<T> chromosome, GAEngineConfig config);
}

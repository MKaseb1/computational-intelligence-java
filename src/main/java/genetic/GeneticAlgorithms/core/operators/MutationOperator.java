package genetic.GeneticAlgorithms.core.operators;

import genetic.GeneticAlgorithms.core.Chromosome;
import genetic.GeneticAlgorithms.engine.GAEngineConfig;

/**
 * Strategy interface for mutation operators.
 * @param <T> The type of the genes in the chromosome.
 */
public interface MutationOperator<T> {
    void mutate(Chromosome<T> chromosome, GAEngineConfig config);
}

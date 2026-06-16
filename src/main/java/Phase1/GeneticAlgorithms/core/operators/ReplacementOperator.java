package Phase1.GeneticAlgorithms.core.operators;

import Phase1.GeneticAlgorithms.core.Chromosome;
import Phase1.GeneticAlgorithms.engine.GAEngineConfig;

import java.util.List;

/**
 * Strategy interface for replacement operators.
 * Defines how the next generation is formed from the current population and offspring.
 * @param <T> The type of the genes in the chromosome.
 */
public interface ReplacementOperator<T> {
    List<Chromosome<T>> replace(List<Chromosome<T>> oldPopulation, List<Chromosome<T>> offspring, GAEngineConfig config);
}

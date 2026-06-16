package genetic.GeneticAlgorithms.core.operators;

import java.util.List;

import genetic.GeneticAlgorithms.core.Chromosome;
import genetic.GeneticAlgorithms.engine.GAEngineConfig;

/**
 * Strategy interface for replacement operators.
 * Defines how the next generation is formed from the current population and offspring.
 * @param <T> The type of the genes in the chromosome.
 */
public interface ReplacementOperator<T> {
    List<Chromosome<T>> replace(List<Chromosome<T>> oldPopulation, List<Chromosome<T>> offspring, GAEngineConfig config);
}

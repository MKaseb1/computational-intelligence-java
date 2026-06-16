package genetic.GeneticAlgorithms.core.operators;

import java.util.List;

import genetic.GeneticAlgorithms.core.Chromosome;
import genetic.GeneticAlgorithms.engine.GAEngineConfig;

/**
 * Strategy interface for crossover operators.
 * @param <T> The type of the genes in the chromosome.
 */
public interface CrossoverOperator<T> {
    List<Chromosome<T>> crossover(List<Chromosome<T>> parents, GAEngineConfig config);
}

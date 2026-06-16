package Phase1.GeneticAlgorithms.core.operators;

import Phase1.GeneticAlgorithms.core.Chromosome;
import Phase1.GeneticAlgorithms.engine.GAEngineConfig;

import java.util.List;

/**
 * Strategy interface for crossover operators.
 * @param <T> The type of the genes in the chromosome.
 */
public interface CrossoverOperator<T> {
    List<Chromosome<T>> crossover(List<Chromosome<T>> parents, GAEngineConfig config);
}

package genetic.GeneticAlgorithms.core.operators;

import java.util.List;

import genetic.GeneticAlgorithms.core.Chromosome;
import genetic.GeneticAlgorithms.engine.GAEngineConfig;

/**
 * Strategy interface for selection operators.
 * @param <T> The type of the genes in the chromosome.
 */
public interface SelectionOperator<T> {
    List<Chromosome<T>> select(List<Chromosome<T>> population, GAEngineConfig config);
}

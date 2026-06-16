package Phase1.GeneticAlgorithms.core.operators;

import Phase1.GeneticAlgorithms.core.Chromosome;
import Phase1.GeneticAlgorithms.engine.GAEngineConfig;

import java.util.List;

/**
 * Strategy interface for selection operators.
 * @param <T> The type of the genes in the chromosome.
 */
public interface SelectionOperator<T> {
    List<Chromosome<T>> select(List<Chromosome<T>> population, GAEngineConfig config);
}

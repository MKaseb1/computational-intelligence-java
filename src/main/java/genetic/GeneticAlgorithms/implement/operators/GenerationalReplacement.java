package genetic.GeneticAlgorithms.implement.operators;

import java.util.List;

import genetic.GeneticAlgorithms.core.Chromosome;
import genetic.GeneticAlgorithms.core.operators.ReplacementOperator;
import genetic.GeneticAlgorithms.engine.GAEngineConfig;

/**
 * Implements a generational replacement strategy (GGA).
 * In this strategy, the entire parent population is replaced by the offspring.
 * @param <T> The type of the genes in the chromosome.
 */
public class GenerationalReplacement<T> implements ReplacementOperator<T> {
    @Override
    public List<Chromosome<T>> replace(List<Chromosome<T>> oldPopulation, List<Chromosome<T>> offspring, GAEngineConfig config) {
        // In a pure generational model, the new population is simply the offspring.
        return offspring;
    }
}

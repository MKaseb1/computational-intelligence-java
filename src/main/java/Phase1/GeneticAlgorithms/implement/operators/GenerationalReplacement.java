package Phase1.GeneticAlgorithms.implement.operators;

import Phase1.GeneticAlgorithms.core.Chromosome;
import Phase1.GeneticAlgorithms.engine.GAEngineConfig;
import Phase1.GeneticAlgorithms.core.operators.ReplacementOperator;

import java.util.List;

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

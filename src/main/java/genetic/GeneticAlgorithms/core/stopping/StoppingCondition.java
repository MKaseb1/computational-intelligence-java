package genetic.GeneticAlgorithms.core.stopping;

import java.util.List;

import genetic.GeneticAlgorithms.core.Chromosome;

/**
 * A functional interface for defining stopping conditions for the genetic algorithm.
 * @param <T> The type of the genes in the chromosome.
 */
@FunctionalInterface
public interface StoppingCondition<T> {
    /**
     * Checks if the stopping condition is met.
     * @param population The current population.
     * @param generation The current generation number.
     * @param bestFitness The best fitness achieved so far.
     * @return true if the algorithm should stop, false otherwise.
     */
    boolean shouldStop(List<Chromosome<T>> population, int generation, double bestFitness);
}


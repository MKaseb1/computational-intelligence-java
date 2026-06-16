package genetic.GeneticAlgorithms.core;

/**
 * A strategy interface for calculating the fitness of a chromosome.
 * @param <T> The type of the genes in the chromosome.
 */
@FunctionalInterface
public interface FitnessFunction<T> {
    double calculate(Chromosome<T> chromosome);
}



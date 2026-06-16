package genetic.GeneticAlgorithms.core;

import java.util.List;

/**
 * Represents a chromosome in a genetic algorithm.
 * This interface uses the Strategy Pattern for fitness calculation.
 * @param <T> The type of the genes in the chromosome.
 */
public interface Chromosome<T> extends Cloneable {
    List<T> getGenes();
    double getFitness();
    void setFitness(double fitness);
    Chromosome<T> newInstance(List<T> genes);
    Chromosome<T> clone();
}



package genetic.GeneticAlgorithms.core.infeasibility;

import genetic.GeneticAlgorithms.core.Chromosome;


public interface InfeasibilityHandler<T> {

    Chromosome<T> handle(Chromosome<T> chromosome);
}
package Phase1.GeneticAlgorithms.core.infeasibility;

import Phase1.GeneticAlgorithms.core.Chromosome;


public interface InfeasibilityHandler<T> {

    Chromosome<T> handle(Chromosome<T> chromosome);
}
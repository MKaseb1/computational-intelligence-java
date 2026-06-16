package genetic.GeneticAlgorithms.implement.stopping;

import java.util.List;

import genetic.GeneticAlgorithms.core.Chromosome;
import genetic.GeneticAlgorithms.core.stopping.StoppingCondition;

public class MaxGenerationsCondition<T> implements StoppingCondition<T> {
    private final int maxGenerations;

    public MaxGenerationsCondition(int maxGenerations) {
        this.maxGenerations = maxGenerations;
    }

    @Override
    public boolean shouldStop(List<Chromosome<T>> population, int generation, double bestFitness) {
        return generation >= maxGenerations;
    }
}


package Phase1.GeneticAlgorithms.implement.stopping;

import Phase1.GeneticAlgorithms.core.Chromosome;
import Phase1.GeneticAlgorithms.core.stopping.StoppingCondition;

import java.util.List;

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


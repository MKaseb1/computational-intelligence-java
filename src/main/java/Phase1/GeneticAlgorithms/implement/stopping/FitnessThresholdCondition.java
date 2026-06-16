package Phase1.GeneticAlgorithms.implement.stopping;

import Phase1.GeneticAlgorithms.core.Chromosome;
import Phase1.GeneticAlgorithms.core.stopping.StoppingCondition;

import java.util.List;

public class FitnessThresholdCondition<T> implements StoppingCondition<T> {
    private final double fitnessThreshold;

    public FitnessThresholdCondition(double fitnessThreshold) {
        this.fitnessThreshold = fitnessThreshold;
    }

    @Override
    public boolean shouldStop(List<Chromosome<T>> population, int generation, double bestFitness) {
        return bestFitness >= fitnessThreshold;
    }
}


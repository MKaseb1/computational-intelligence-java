package genetic.GeneticAlgorithms.implement.stopping;

import java.util.List;

import genetic.GeneticAlgorithms.core.Chromosome;
import genetic.GeneticAlgorithms.core.stopping.StoppingCondition;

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


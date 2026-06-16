package Phase1.GeneticAlgorithms.implement.stopping;

import Phase1.GeneticAlgorithms.core.Chromosome;
import Phase1.GeneticAlgorithms.core.stopping.StoppingCondition;

import java.util.List;

public class EarlyStoppingCondition<T> implements StoppingCondition<T> {
    private final int patience;
    private double bestFitnessSoFar = Double.NEGATIVE_INFINITY;
    private int generationsWithoutImprovement = 0;

    public EarlyStoppingCondition(int patience) {
        if (patience <= 0) {
            throw new IllegalArgumentException("Patience must be a positive integer.");
        }
        this.patience = patience;
    }

    @Override
    public boolean shouldStop(List<Chromosome<T>> population, int generation, double bestFitness) {
        if (bestFitness > bestFitnessSoFar) {
            bestFitnessSoFar = bestFitness;
            generationsWithoutImprovement = 0;
        } else {
            generationsWithoutImprovement++;
        }
        return generationsWithoutImprovement >= patience;
    }
}


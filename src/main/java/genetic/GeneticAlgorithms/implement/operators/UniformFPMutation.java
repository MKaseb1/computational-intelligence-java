package genetic.GeneticAlgorithms.implement.operators;

import java.util.List;
import java.util.Random;

import genetic.GeneticAlgorithms.core.Chromosome;
import genetic.GeneticAlgorithms.core.operators.MutationOperator;
import genetic.GeneticAlgorithms.engine.GAEngineConfig;

public class UniformFPMutation implements MutationOperator<Double> {

    private final double mutationRate;
    private final double minValue;
    private final double maxValue;
    private final Random random = new Random();

    public UniformFPMutation(double mutationRate, double minValue, double maxValue) {
        this.mutationRate = mutationRate;
        this.minValue = minValue;
        this.maxValue = maxValue;
    }

    @Override
    public void mutate(Chromosome<Double> chromosome, GAEngineConfig config) {
        List<Double> genes = chromosome.getGenes();

        for (int i = 0; i < genes.size(); i++) {
            if (random.nextDouble() < mutationRate) {
                double xi = genes.get(i);

                // Determine mutation direction and distance
                double r1 = random.nextDouble();
                double deltaL = xi - minValue;
                double deltaU = maxValue - xi;

                double delta;
                boolean moveLeft;

                if (r1 <= 0.5) {
                    delta = deltaL;
                    moveLeft = true;
                } else {
                    delta = deltaU;
                    moveLeft = false;
                }

                // Apply uniform mutation within the valid range
                double r2 = random.nextDouble() * delta;
                double newXi = moveLeft ? (xi - r2) : (xi + r2);

                genes.set(i, newXi);
            }
        }
    }
}

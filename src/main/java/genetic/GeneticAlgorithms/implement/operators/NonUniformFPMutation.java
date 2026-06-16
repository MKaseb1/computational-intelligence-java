package genetic.GeneticAlgorithms.implement.operators;

import java.util.List;
import java.util.Random;

import genetic.GeneticAlgorithms.core.Chromosome;
import genetic.GeneticAlgorithms.core.operators.MutationOperator;
import genetic.GeneticAlgorithms.engine.GAEngineConfig;

public class NonUniformFPMutation implements MutationOperator<Double> {

    private final double mutationRate;
    private final double minValue;
    private final double maxValue;
    private final double b;  // Controls non-uniformity
    private final Random random = new Random();

    public NonUniformFPMutation(double mutationRate, double minValue, double maxValue, double b) {
        this.mutationRate = mutationRate;
        this.minValue = minValue;
        this.maxValue = maxValue;
        this.b = b;
    }

    @Override
    public void mutate(Chromosome<Double> chromosome, GAEngineConfig config) {
        List<Double> genes = chromosome.getGenes();
        int t = config.getCurrentGeneration();
        int T = config.getMaxGenerations();

        for (int i = 0; i < genes.size(); i++) {
            if (random.nextDouble() < mutationRate) {
                double xi = genes.get(i);
                double r1 = random.nextDouble();

                double deltaL = xi - minValue;
                double deltaU = maxValue - xi;

                // Decide mutation direction and magnitude
                boolean moveLeft = r1 <= 0.5;
                double y = moveLeft ? deltaL : deltaU;

                double r2 = random.nextDouble();
                double delta = y * (1 - Math.pow(r2, Math.pow(1 - (double)t / T, b)));

                double newXi = moveLeft ? xi - delta : xi + delta;
                newXi = Math.max(minValue, Math.min(maxValue, newXi)); // Clamp to valid range

                genes.set(i, newXi);
            }
        }
    }
}

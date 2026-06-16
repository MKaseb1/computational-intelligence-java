package genetic.GeneticAlgorithms.implement.operators;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import genetic.GeneticAlgorithms.core.Chromosome;
import genetic.GeneticAlgorithms.core.operators.CrossoverOperator;
import genetic.GeneticAlgorithms.engine.GAEngineConfig;

public class UniformCrossover implements CrossoverOperator<Double> {

    private final double mixingRatio;
    private final Random random = new Random();

    public UniformCrossover(double mixingRatio) {
        this.mixingRatio = mixingRatio;
    }

    @Override
    public List<Chromosome<Double>> crossover(List<Chromosome<Double>> parents, GAEngineConfig config) {
        List<Chromosome<Double>> offspring = new ArrayList<>();

        if (parents == null || parents.size() % 2 != 0) {
            throw new IllegalArgumentException("Number of parents must be even and non-null.");
        }

        for (int i = 0; i < parents.size() - 1; i += 2) {
            Chromosome<Double> parent1 = parents.get(i);
            Chromosome<Double> parent2 = parents.get(i + 1);

            int length = parent1.getGenes().size();
            List<Double> child1Genes = new ArrayList<>(length);
            List<Double> child2Genes = new ArrayList<>(length);

            // Swap each gene between parents with probability = mixingRatio
            for (int g = 0; g < length; g++) {
                if (random.nextDouble() < mixingRatio) {
                    child1Genes.add(parent1.getGenes().get(g));
                    child2Genes.add(parent2.getGenes().get(g));
                } else {
                    child1Genes.add(parent2.getGenes().get(g));
                    child2Genes.add(parent1.getGenes().get(g));
                }
            }

            offspring.add(parent1.newInstance(child1Genes));
            offspring.add(parent2.newInstance(child2Genes));
        }

        // Clone last parent if population size is odd
        if (parents.size() % 2 != 0) {
            offspring.add(parents.get(parents.size() - 1).clone());
        }

        return offspring;
    }
}

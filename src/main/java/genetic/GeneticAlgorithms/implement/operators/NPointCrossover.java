package genetic.GeneticAlgorithms.implement.operators;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import genetic.GeneticAlgorithms.core.Chromosome;
import genetic.GeneticAlgorithms.core.operators.CrossoverOperator;
import genetic.GeneticAlgorithms.engine.GAEngineConfig;

public class NPointCrossover implements CrossoverOperator<Double> {

    private final int nPoints;
    private final Random random = new Random();

    public NPointCrossover(int nPoints) {
        this.nPoints = nPoints;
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

            // Randomly choose distinct crossover points
            List<Integer> crossoverPoints = new ArrayList<>();
            while (crossoverPoints.size() < nPoints) {
                int point = random.nextInt(length - 1) + 1;
                if (!crossoverPoints.contains(point)) {
                    crossoverPoints.add(point);
                }
            }
            Collections.sort(crossoverPoints);

            List<Double> child1Genes = new ArrayList<>();
            List<Double> child2Genes = new ArrayList<>();
            boolean swap = false;
            int last = 0;

            // Alternate gene segments between parents at each crossover point
            for (int point : crossoverPoints) {
                if (!swap) {
                    child1Genes.addAll(parent1.getGenes().subList(last, point));
                    child2Genes.addAll(parent2.getGenes().subList(last, point));
                } else {
                    child1Genes.addAll(parent2.getGenes().subList(last, point));
                    child2Genes.addAll(parent1.getGenes().subList(last, point));
                }
                swap = !swap;
                last = point;
            }

            // Add remaining segment after the last crossover point
            if (!swap) {
                child1Genes.addAll(parent1.getGenes().subList(last, length));
                child2Genes.addAll(parent2.getGenes().subList(last, length));
            } else {
                child1Genes.addAll(parent2.getGenes().subList(last, length));
                child2Genes.addAll(parent1.getGenes().subList(last, length));
            }

            offspring.add(parent1.newInstance(child1Genes));
            offspring.add(parent2.newInstance(child2Genes));
        }

        // Clone the last parent if population size is odd
        if (parents.size() % 2 != 0) {
            offspring.add(parents.get(parents.size() - 1).clone());
        }

        return offspring;
    }
}

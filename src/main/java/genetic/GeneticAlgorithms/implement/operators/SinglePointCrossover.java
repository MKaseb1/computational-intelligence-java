package genetic.GeneticAlgorithms.implement.operators;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import genetic.GeneticAlgorithms.core.Chromosome;
import genetic.GeneticAlgorithms.core.operators.CrossoverOperator;
import genetic.GeneticAlgorithms.engine.GAEngineConfig;

public class SinglePointCrossover<T> implements CrossoverOperator<T> {

    @Override
    public List<Chromosome<T>> crossover(List<Chromosome<T>> parents, GAEngineConfig config) {
        if (parents == null || parents.size() % 2 != 0) {
            throw new IllegalArgumentException("Number of parents must be even and non-null.");
        }

        List<Chromosome<T>> offspring = new ArrayList<>();
        Random rand = new Random();

        for (int i = 0; i < parents.size() - 1; i += 2) {
            Chromosome<T> parent1 = parents.get(i);
            Chromosome<T> parent2 = parents.get(i + 1);

            int size = parent1.getGenes().size();
            if (size != parent2.getGenes().size()) {
                throw new IllegalArgumentException("Parents must have the same chromosome length.");
            }

            int crossoverPoint = rand.nextInt(size);

            // Create offspring by swapping gene segments after the crossover point
            List<T> child1Genes = new ArrayList<>();
            child1Genes.addAll(parent1.getGenes().subList(0, crossoverPoint));
            child1Genes.addAll(parent2.getGenes().subList(crossoverPoint, size));

            List<T> child2Genes = new ArrayList<>();
            child2Genes.addAll(parent2.getGenes().subList(0, crossoverPoint));
            child2Genes.addAll(parent1.getGenes().subList(crossoverPoint, size));

            Chromosome<T> child1 = parent1.newInstance(child1Genes);
            Chromosome<T> child2 = parent2.newInstance(child2Genes);

            offspring.add(child1);
            offspring.add(child2);
        }

        return offspring;
    }
}

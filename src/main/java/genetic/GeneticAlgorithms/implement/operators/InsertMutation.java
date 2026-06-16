package genetic.GeneticAlgorithms.implement.operators;

import java.util.List;
import java.util.Random;

import genetic.GeneticAlgorithms.core.Chromosome;
import genetic.GeneticAlgorithms.core.operators.MutationOperator;
import genetic.GeneticAlgorithms.engine.GAEngineConfig;

public class InsertMutation<T> implements MutationOperator<T> {
    private final Random random = new Random();

    @Override
    public void mutate(Chromosome<T> chromosome, GAEngineConfig config) {
        if (chromosome == null) {
            throw new IllegalArgumentException("Chromosome cannot be null.");
        }

        List<T> genes = chromosome.getGenes();
        int size = genes.size();
        if (size < 2)
            return; // No mutation possible for very short chromosomes

        // Apply mutation based on configured probability
        double pm = config != null ? config.getMutationProbability() : 1.0;
        if (random.nextDouble() > pm)
            return;

        // Select two distinct positions for insertion
        int from = random.nextInt(size);
        int to = random.nextInt(size);
        while (to == from) {
            to = random.nextInt(size);
        }

        // Remove one gene and reinsert it at another position
        T gene = genes.remove(from);
        if (from < to)
            genes.add(to - 1, gene);
        else
            genes.add(to, gene);
    }
}

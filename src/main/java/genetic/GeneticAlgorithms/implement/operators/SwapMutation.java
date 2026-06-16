package genetic.GeneticAlgorithms.implement.operators;

import java.util.Collections;
import java.util.List;
import java.util.Random;

import genetic.GeneticAlgorithms.core.Chromosome;
import genetic.GeneticAlgorithms.core.operators.MutationOperator;
import genetic.GeneticAlgorithms.engine.GAEngineConfig;

public class SwapMutation<T> implements MutationOperator<T> {
    private final Random random = new Random();

    @Override
    public void mutate(Chromosome<T> chromosome, GAEngineConfig config) {
        if (chromosome == null) {
            throw new IllegalArgumentException("Chromosome cannot be null.");
        }

        List<T> genes = chromosome.getGenes();
        int size = genes.size();
        if (size < 2) return;

        double pm = config != null ? config.getMutationProbability() : 1.0;
        if (random.nextDouble() > pm) return;

        // Swap two random gene positions (common in permutation chromosomes)
        int i = random.nextInt(size);
        int j = random.nextInt(size - 1);
        if (j >= i) j++; // ensure distinct indices

        Collections.swap(genes, i, j);
    }
}

package genetic.GeneticAlgorithms.implement.operators;

import java.util.*;

import genetic.GeneticAlgorithms.core.Chromosome;
import genetic.GeneticAlgorithms.core.operators.CrossoverOperator;
import genetic.GeneticAlgorithms.engine.GAEngineConfig;

public class Order1Crossover<T> implements CrossoverOperator<T> {

    private final Random rng = new Random();

    public List<Chromosome<T>> crossover(List<Chromosome<T>> parents, GAEngineConfig config) {

        List<Chromosome<T>> offspring = new ArrayList<>();

        if (parents == null || parents.size() % 2 != 0) {
            throw new IllegalArgumentException("Number of parents must be even and non-null.");
        }

        for (int i = 0; i < parents.size() / 2; i++) {

            Chromosome<T> parent1 = parents.get(i * 2);
            Chromosome<T> parent2 = parents.get(i * 2 + 1);

            List<T> genes1 = parent1.getGenes();
            List<T> genes2 = parent2.getGenes();

            if (genes1.size() != genes2.size()) {
                throw new IllegalArgumentException("Parents must have the same chromosome length.");
            }

            int n = genes1.size();

            int a = rng.nextInt(n);
            int b = rng.nextInt(n - 1);
            if (b >= a)
                b++;
            int l = Math.min(a, b);
            int r = Math.max(a, b);

            List<T> child1 = new ArrayList<>(Collections.nCopies(n, null));
            List<T> child2 = new ArrayList<>(Collections.nCopies(n, null));

            for (int j = l; j <= r; j++) {
                child1.set(j, genes1.get(j));
                child2.set(j, genes2.get(j));
            }

            fillRemaining(child1, genes2, l, r);
            fillRemaining(child2, genes1, l, r);

            Chromosome<T> offspring1 = parent1.newInstance(child1);
            Chromosome<T> offspring2 = parent2.newInstance(child2);

            offspring.add(offspring1);
            offspring.add(offspring2);
        }
        return offspring;
    }

    // Fill empty positions in child with non-duplicate genes from donor
    private void fillRemaining(List<T> child, List<T> donor, int l, int r) {
        Set<T> present = new HashSet<>();
        for (T g : child) {
            if (g != null)
                present.add(g);
        }

        int idx = (r + 1) % child.size();
        for (T gene : donor) {
            if (present.contains(gene))
                continue;
            while (child.get(idx) != null) {
                idx = (idx + 1) % child.size();
            }
            child.set(idx, gene);
            present.add(gene);
            idx = (idx + 1) % child.size();
        }
    }
}

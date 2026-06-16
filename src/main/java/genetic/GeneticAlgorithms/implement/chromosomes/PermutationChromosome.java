package genetic.GeneticAlgorithms.implement.chromosomes;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import genetic.GeneticAlgorithms.core.Chromosome;

public class PermutationChromosome implements Chromosome<Integer> {
    private final List<Integer> genes;
    private double fitness = Double.NEGATIVE_INFINITY;

    public PermutationChromosome(int length) {
        this.genes = IntStream.range(0, length).boxed().collect(Collectors.toList());
        Collections.shuffle(this.genes);
    }

    public PermutationChromosome(List<Integer> genes) {
        this.genes = genes;
    }

    @Override
    public List<Integer> getGenes() {
        return genes;
    }

    @Override
    public double getFitness() {
        return fitness;
    }

    @Override
    public void setFitness(double fitness) {
        this.fitness = fitness;
    }

    @Override
    public Chromosome<Integer> newInstance(List<Integer> genes) {
        return new PermutationChromosome(genes);
    }

    @Override
    public Chromosome<Integer> clone() {
        return new PermutationChromosome(genes);
    }
}

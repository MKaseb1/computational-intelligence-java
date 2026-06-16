package genetic.GeneticAlgorithms.implement.chromosomes;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import genetic.GeneticAlgorithms.core.Chromosome;

public class IntegerChromosome implements Chromosome<Integer> {
    private final List<Integer> genes;
    private double fitness = Double.NEGATIVE_INFINITY;
    private final int min;
    private final int max;

    public IntegerChromosome(int length, int min, int max) {
        this.min = min;
        this.max = max;
        Random rand = new Random();
        this.genes = rand.ints(length, min, max + 1).boxed().collect(Collectors.toList());
    }

    public IntegerChromosome(List<Integer> genes, int min, int max) {
        this.genes = genes;
        this.min = min;
        this.max = max;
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
        return new IntegerChromosome(genes, min, max);
    }

    @Override
    public Chromosome<Integer> clone() {
        return new IntegerChromosome(genes, min, max);
    }
}


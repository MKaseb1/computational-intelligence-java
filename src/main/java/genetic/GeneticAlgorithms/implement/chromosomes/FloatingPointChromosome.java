package genetic.GeneticAlgorithms.implement.chromosomes;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import genetic.GeneticAlgorithms.core.Chromosome;

public class FloatingPointChromosome implements Chromosome<Double> {
    private final List<Double> genes;
    private double fitness = Double.NEGATIVE_INFINITY;
    private final double min;
    private final double max;

    public FloatingPointChromosome(int length, double min, double max) {
        this.min = min;
        this.max = max;
        Random rand = new Random();
        this.genes = rand.doubles(length, min, max).boxed().collect(Collectors.toList());
    }

    public FloatingPointChromosome(List<Double> genes, double min, double max) {
        this.genes = genes;
        this.min = min;
        this.max = max;
    }

    @Override
    public List<Double> getGenes() {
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
    public Chromosome<Double> newInstance(List<Double> genes) {
        return new FloatingPointChromosome(genes, min, max);
    }

    @Override
    public Chromosome<Double> clone() {
        return new FloatingPointChromosome(genes, min, max);
    }
}


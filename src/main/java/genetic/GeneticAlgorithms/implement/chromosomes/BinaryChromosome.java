package genetic.GeneticAlgorithms.implement.chromosomes;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import genetic.GeneticAlgorithms.core.Chromosome;

public class BinaryChromosome implements Chromosome<Integer> {

    private final List<Integer> genes;
    private double fitness = Double.NEGATIVE_INFINITY;

    public BinaryChromosome(int length) {
        Random rand = new Random();
        this.genes = rand.ints(length, 0, 2).boxed().collect(Collectors.toList());
    }

    public BinaryChromosome(List<Integer> genes) {
        this.genes = new ArrayList<>(genes);
    }

    @Override
    public List<Integer> getGenes() {
        return new ArrayList<>(genes);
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
        return new BinaryChromosome(genes);
    }

    @Override
    public Chromosome<Integer> clone() {
        return new BinaryChromosome(this.genes);
    }
}


package genetic.GeneticAlgorithms.implement.operators;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import genetic.GeneticAlgorithms.core.Chromosome;
import genetic.GeneticAlgorithms.core.operators.SelectionOperator;
import genetic.GeneticAlgorithms.engine.GAEngineConfig;

public class RouletteWheelSelection<T> implements SelectionOperator<T> {

    @Override
    public List<Chromosome<T>> select(List<Chromosome<T>> population, GAEngineConfig config) {
        List<Chromosome<T>> selectedParents = new ArrayList<>();
        double totalFitness = population.stream().mapToDouble(Chromosome::getFitness).sum();
        Random rand = new Random();

        // Select parents proportionally to their fitness
        for (int i = 0; i < config.getNumParents(); i++) {
            double randomValue = rand.nextDouble() * totalFitness;
            double currentSum = 0;

            for (Chromosome<T> chromosome : population) {
                currentSum += chromosome.getFitness();
                if (currentSum >= randomValue) {
                    selectedParents.add(chromosome.clone());
                    break;
                }
            }
        }
        return selectedParents;
    }
}

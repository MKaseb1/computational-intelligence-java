package genetic.GeneticAlgorithms.implement.operators;

import java.util.ArrayList;
import java.util.List;

import genetic.GeneticAlgorithms.core.Chromosome;
import genetic.GeneticAlgorithms.core.operators.ReplacementOperator;
import genetic.GeneticAlgorithms.engine.GAEngineConfig;

public class ElitismReplacement<T> implements ReplacementOperator<T> {
    private final double elitismRate;

    public ElitismReplacement(double elitismRate) {
        if (elitismRate < 0 || elitismRate > 1) {
            throw new IllegalArgumentException("Elitism rate must be between 0 and 1");
        }
        this.elitismRate = elitismRate;
    }

    @Override
    public List<Chromosome<T>> replace(List<Chromosome<T>> oldPopulation, List<Chromosome<T>> offspring,
            GAEngineConfig config) {
        int populationSize = config.getPopulationSize();
        int eliteCount = (int) Math.round(populationSize * elitismRate);

        List<Chromosome<T>> nextGeneration = new ArrayList<>(populationSize);

        List<Chromosome<T>> sortedOldPopulation = new ArrayList<>(oldPopulation);
        sortedOldPopulation.sort((c1, c2) -> Double.compare(c2.getFitness(), c1.getFitness()));

        for (int i = 0; i < eliteCount && i < sortedOldPopulation.size(); i++) {
            nextGeneration.add(sortedOldPopulation.get(i));
        }

        List<Chromosome<T>> sortedOffspring = new ArrayList<>(offspring);
        sortedOffspring.sort((c1, c2) -> Double.compare(c2.getFitness(), c1.getFitness()));

        for (int i = 0; i < populationSize - eliteCount && i < sortedOffspring.size(); i++) {
            nextGeneration.add(sortedOffspring.get(i));
        }

        // If we still haven't filled the population (due to insufficient offspring),
        // fill with remaining individuals from old population
        if (nextGeneration.size() < populationSize) {
            for (int i = eliteCount; i < sortedOldPopulation.size()
                    && nextGeneration.size() < populationSize; i++) {
                nextGeneration.add(sortedOldPopulation.get(i));
            }
        }

        return nextGeneration;
    }
}

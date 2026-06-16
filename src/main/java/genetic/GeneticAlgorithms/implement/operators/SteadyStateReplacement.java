package genetic.GeneticAlgorithms.implement.operators;

import java.util.ArrayList;
import java.util.List;

import genetic.GeneticAlgorithms.core.Chromosome;
import genetic.GeneticAlgorithms.core.operators.ReplacementOperator;
import genetic.GeneticAlgorithms.engine.GAEngineConfig;

public class SteadyStateReplacement<T> implements ReplacementOperator<T> {

    private final int replacementCount;

    public SteadyStateReplacement(int replacementCount) {
        this.replacementCount = replacementCount;
    }

    @Override
    public List<Chromosome<T>> replace(List<Chromosome<T>> oldPopulation,
                                       List<Chromosome<T>> offspring,
                                       GAEngineConfig config) {

        List<Chromosome<T>> newPopulation = new ArrayList<>(oldPopulation);

        // Replace weakest individuals with the best offspring
        newPopulation.sort((c1, c2) -> Double.compare(c1.getFitness(), c2.getFitness()));
        offspring.sort((c1, c2) -> Double.compare(c2.getFitness(), c1.getFitness()));

        int k = Math.min(replacementCount, Math.min(newPopulation.size(), offspring.size()));
        for (int i = 0; i < k; i++) {
            newPopulation.set(i, offspring.get(i));
        }

        return newPopulation;
    }
}

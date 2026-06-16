package genetic.NQueen;

import genetic.GeneticAlgorithms.core.Chromosome;
import genetic.GeneticAlgorithms.core.FitnessFunction;

public class NQueenFitnessFunction implements FitnessFunction<Integer> {
    private final int N;
    public boolean maximize = true;

    public NQueenFitnessFunction(int N, boolean maximize) {
        this.N = N;
        this.maximize = maximize;
    }

    @Override
    public double calculate(Chromosome<Integer> chromosome) {
        int attacks = 0;
        var genes = chromosome.getGenes();
        for (int i = 0; i < N; i++) {
            for (int j = i + 1; j < N; j++) {
                if (genes.get(i) - genes.get(j) == j - i || genes.get(j) - genes.get(i) == j - i) {
                    attacks++;
                }
            }
        }
        return maximize ? -attacks : attacks;
    }

}

package genetic.NQueen;

import java.util.ArrayList;
import java.util.List;

import genetic.GeneticAlgorithms.core.Chromosome;
import genetic.GeneticAlgorithms.core.FitnessFunction;
import genetic.GeneticAlgorithms.core.operators.CrossoverOperator;
import genetic.GeneticAlgorithms.core.operators.MutationOperator;
import genetic.GeneticAlgorithms.core.operators.ReplacementOperator;
import genetic.GeneticAlgorithms.core.operators.SelectionOperator;
import genetic.GeneticAlgorithms.engine.GAEngine;
import genetic.GeneticAlgorithms.engine.GAEngineConfig;
import genetic.GeneticAlgorithms.implement.chromosomes.PermutationChromosome;
import genetic.GeneticAlgorithms.implement.operators.ElitismReplacement;
import genetic.GeneticAlgorithms.implement.operators.Order1Crossover;
import genetic.GeneticAlgorithms.implement.operators.SwapMutation;
import genetic.GeneticAlgorithms.implement.operators.TournamentSelection;
import genetic.GeneticAlgorithms.implement.stopping.FitnessThresholdCondition;
import genetic.GeneticAlgorithms.implement.stopping.MaxGenerationsCondition;

public class NQueenSolver {
    private final int N;
    private final GAEngineConfig config;
    private Chromosome<Integer> bestSolution;
    private long executionTimeNanos;

    public NQueenSolver(int N) {
        // Validate N
        if (N <= 0) {
            throw new IllegalArgumentException("N must be greater than 0. Current value: " + N);
        }
        
        this.N = N;
        this.config = createDefaultConfig();
    }

    public NQueenSolver(int N, GAEngineConfig config) {
        // Validate N
        if (N <= 0) {
            throw new IllegalArgumentException("N must be greater than 0. Current value: " + N);
        }
        
        this.N = N;
        this.config = config;
    }

    private GAEngineConfig createDefaultConfig() {
        GAEngineConfig config = new GAEngineConfig();
        config.setPopulationSize(200);
        config.setNumParents(2);
        config.setCrossoverProbability(0.85);
        config.setMutationProbability(0.15);
        config.setTournamentSize(5);
        return config;
    }

    public void solve() {
        solve(1000, 0.0);
    }

    public void solve(int maxGenerations, double fitnessThreshold) {
        System.out.println("=== N-Queens Problem Solver using Genetic Algorithm ===");
        System.out.println("Board Size: " + N + "x" + N);
        System.out.println();

        // 1. Define the Fitness Function (N-Queens)
        FitnessFunction<Integer> fitnessFunction = new NQueenFitnessFunction(N, true);

        // 2. Instantiate Operators (suitable for permutation chromosomes)
        SelectionOperator<Integer> selectionOperator = new TournamentSelection<>();
        CrossoverOperator<Integer> crossoverOperator = new Order1Crossover<>();
        MutationOperator<Integer> mutationOperator = new SwapMutation<>();
        ReplacementOperator<Integer> replacementOperator = new ElitismReplacement<>(0.1);

        // 3. Create the GA Engine
        GAEngine<Integer> gaEngine = new GAEngine<>(
                fitnessFunction,
                selectionOperator,
                crossoverOperator,
                mutationOperator,
                replacementOperator,
                config
        );

        // 4. Add Stopping Conditions
        gaEngine.addStoppingCondition(new MaxGenerationsCondition<>(maxGenerations));
        gaEngine.addStoppingCondition(new FitnessThresholdCondition<>(fitnessThreshold));

        // 5. Create Initial Population (random permutations)
        List<Chromosome<Integer>> initialPopulation = new ArrayList<>();
        for (int i = 0; i < config.getPopulationSize(); i++) {
            initialPopulation.add(new PermutationChromosome(N));
        }

        // 6. Run the GA
        System.out.println("Starting Genetic Algorithm...");
        System.out.println("Population Size: " + config.getPopulationSize());
        System.out.println("Crossover Probability: " + config.getCrossoverProbability());
        System.out.println("Mutation Probability: " + config.getMutationProbability());
        System.out.println();

        // Start timing
        long startTime = System.nanoTime();

        List<Chromosome<Integer>> finalPopulation = gaEngine.run(initialPopulation);

        // End timing
        long endTime = System.nanoTime();
        executionTimeNanos = endTime - startTime;

        // 7. Find best solution
        bestSolution = finalPopulation.stream()
                .max((c1, c2) -> Double.compare(c1.getFitness(), c2.getFitness()))
                .orElse(null);
    }

    public void printResults() {
        double durationSeconds = executionTimeNanos / 1_000_000_000.0;

        if (bestSolution != null) {
            System.out.println("\n=== Results ===");
            System.out.println("Execution Time: " + String.format("%.3f", durationSeconds) + " seconds (" + executionTimeNanos / 1_000_000 + " ms)");
            System.out.println("Best Solution Found:");
            System.out.println("Queen Positions (column index for each row): " + bestSolution.getGenes());
            System.out.println("Fitness (number of attacking pairs): " + (int) (-1 * bestSolution.getFitness()));
            System.out.println();

            if (bestSolution.getFitness() == 0.0) {
                System.out.println("Perfect solution found! No queens are attacking each other.");
            } else {
                System.out.println("Solution has " + (int) (-1 * bestSolution.getFitness()) + " attacking pairs.");
            }

            System.out.println("\nBoard Visualization:");
            printBoard(bestSolution.getGenes(), N);
        } else {
            System.out.println("\n=== Results ===");
            System.out.println("Execution Time: " + String.format("%.3f", durationSeconds) + " seconds (" + executionTimeNanos / 1_000_000 + " ms)");
            System.out.println("No solution found.");
        }
    }

    /**
     * Print the N-Queens board in a visual format
     *
     * @param genes The queen positions (column index for each row)
     * @param N     The board size
     */
    private void printBoard(List<Integer> genes, int N) {
        System.out.println("+" + "---+".repeat(N));
        for (int row = 0; row < N; row++) {
            System.out.print("|");
            for (int col = 0; col < N; col++) {
                if (genes.get(row) == col) {
                    System.out.print(" Q |");
                } else {
                    System.out.print("   |");
                }
            }
            System.out.println();
            System.out.println("+" + "---+".repeat(N));
        }
    }

    // Getters
    public Chromosome<Integer> getBestSolution() {
        return bestSolution;
    }

    public long getExecutionTimeNanos() {
        return executionTimeNanos;
    }

    public double getExecutionTimeSeconds() {
        return executionTimeNanos / 1_000_000_000.0;
    }

    public int getN() {
        return N;
    }

    public boolean isSolutionPerfect() {
        return bestSolution != null && bestSolution.getFitness() == 0.0;
    }
}

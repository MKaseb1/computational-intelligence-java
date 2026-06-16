package genetic.GeneticAlgorithms.engine;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import genetic.GeneticAlgorithms.core.Chromosome;
import genetic.GeneticAlgorithms.core.FitnessFunction;
import genetic.GeneticAlgorithms.core.infeasibility.InfeasibilityHandler;
import genetic.GeneticAlgorithms.core.operators.CrossoverOperator;
import genetic.GeneticAlgorithms.core.operators.MutationOperator;
import genetic.GeneticAlgorithms.core.operators.ReplacementOperator;
import genetic.GeneticAlgorithms.core.operators.SelectionOperator;
import genetic.GeneticAlgorithms.core.stopping.StoppingCondition;

public class GAEngine<T> {

    private final FitnessFunction<T> fitnessFunction;
    private final SelectionOperator<T> selectionOperator;
    private final CrossoverOperator<T> crossoverOperator;
    private final MutationOperator<T> mutationOperator;
    private final ReplacementOperator<T> replacementOperator;
    private final List<StoppingCondition<T>> stoppingConditions;
    private final GAEngineConfig config;

    public GAEngine(FitnessFunction<T> fitnessFunction,
                    SelectionOperator<T> selectionOperator,
                    CrossoverOperator<T> crossoverOperator,
                    MutationOperator<T> mutationOperator,
                    ReplacementOperator<T> replacementOperator,
                    GAEngineConfig config) {
        this.fitnessFunction = fitnessFunction;
        this.selectionOperator = selectionOperator;
        this.crossoverOperator = crossoverOperator;
        this.mutationOperator = mutationOperator;
        this.replacementOperator = replacementOperator;
        this.config = config;
        this.stoppingConditions = new ArrayList<>();
    }

    public GAEngine(FitnessFunction<T> fitnessFunction,
                    SelectionOperator<T> selectionOperator,
                    CrossoverOperator<T> crossoverOperator,
                    MutationOperator<T> mutationOperator,
                    ReplacementOperator<T> replacementOperator) {
        this(fitnessFunction, selectionOperator, crossoverOperator, mutationOperator, replacementOperator, new GAEngineConfig());
    }

    public void addStoppingCondition(StoppingCondition<T> condition) {
        this.stoppingConditions.add(condition);
    }

    public List<Chromosome<T>> run(List<Chromosome<T>> initialPopulation) {
        List<Chromosome<T>> population = new ArrayList<>(initialPopulation);
        int generation = 0;
        double bestFitness = Double.NEGATIVE_INFINITY;

        while (true) {
            // 1. Fitness Evaluation
            for (Chromosome<T> chromosome : population) {
                chromosome.setFitness(fitnessFunction.calculate(chromosome));
            }

            double currentBestFitness = population.stream()
                    .mapToDouble(Chromosome::getFitness)
                    .max()
                    .orElse(Double.NEGATIVE_INFINITY);

            if (currentBestFitness > bestFitness) {
                bestFitness = currentBestFitness;
            }

            // Check stopping conditions
            boolean shouldStop = false;
            for (StoppingCondition<T> condition : stoppingConditions) {
                if (condition.shouldStop(population, generation, bestFitness)) {
                    System.out.println("Stopping condition met: " + condition.getClass().getSimpleName());
                    shouldStop = true;
                    break;
                }
            }
            if (shouldStop) {
                break;
            }

            // 2. Selection
            List<Chromosome<T>> parents = selectionOperator.select(population, config);

            // 3. Crossover
            List<Chromosome<T>> offspring;
            if (new Random().nextDouble() < config.getCrossoverProbability()) {
                offspring = crossoverOperator.crossover(parents, config);
            } else {
                // If no crossover, offspring are clones of parents
                offspring = new ArrayList<>();
                for (Chromosome<T> parent : parents) {
                    offspring.add(parent.clone());
                }
            }

            // 4. Mutation
            for (Chromosome<T> child : offspring) {
                if (new Random().nextDouble() < config.getMutationProbability()) {
                    mutationOperator.mutate(child, config);
                }
            }

            // 5. Apply Infeasibility Handler if configured
            if (config.getInfeasibilityHandler() != null) {
                @SuppressWarnings("unchecked")
                InfeasibilityHandler<T> handler = (InfeasibilityHandler<T>) config.getInfeasibilityHandler();
                List<Chromosome<T>> repairedOffspring = new ArrayList<>();
                for (Chromosome<T> child : offspring) {
                    repairedOffspring.add(handler.handle(child));
                }
                offspring = repairedOffspring;
            }

            // 6. Replacement
            population = replacementOperator.replace(population, offspring, config);
            generation++;
            config.setCurrentGeneration(generation);
        }

        return population;
    }
}

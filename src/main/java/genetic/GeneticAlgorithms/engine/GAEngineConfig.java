package genetic.GeneticAlgorithms.engine;

import genetic.GeneticAlgorithms.core.infeasibility.InfeasibilityHandler;

public class GAEngineConfig {
    private int populationSize = 100;
    private int currentGeneration = 0;
    private int maxGenerations = 100;
    private int numParents = 2;
    private double crossoverProbability = 0.8; // pc
    private double mutationProbability = 0.01; // pm
    private int tournamentSize = 3;
    private InfeasibilityHandler<?> infeasibilityHandler = null;

    public int getPopulationSize() {
        return populationSize;
    }

    public void setPopulationSize(int populationSize) {
        this.populationSize = populationSize;
    }

    public int getMaxGenerations() {
        return maxGenerations;
    }

    public int getCurrentGeneration() {
        return currentGeneration;
    }

    public void setMaxGenerations(int maxGenerations) {
        this.maxGenerations = maxGenerations;
    }

    public void setCurrentGeneration(int currentGeneration) {
        this.currentGeneration = currentGeneration;
    }

    public int getNumParents() {
        return numParents;
    }

    public void setNumParents(int numParents) {
        this.numParents = numParents;
    }

    public double getCrossoverProbability() {
        return crossoverProbability;
    }

    public void setCrossoverProbability(double crossoverProbability) {
        this.crossoverProbability = crossoverProbability;
    }

    public double getMutationProbability() {
        return mutationProbability;
    }

    public void setMutationProbability(double mutationProbability) {
        this.mutationProbability = mutationProbability;
    }
    public int getTournamentSize() {
        return tournamentSize;
    }

    public void setTournamentSize(int tournamentSize) {
        if (tournamentSize < 2) {
            throw new IllegalArgumentException("Tournament size must be >= 2");
        }
        this.tournamentSize = tournamentSize;
    }

    public InfeasibilityHandler<?> getInfeasibilityHandler() {
        return infeasibilityHandler;
    }

    public void setInfeasibilityHandler(InfeasibilityHandler<?> infeasibilityHandler) {
        this.infeasibilityHandler = infeasibilityHandler;
    }
}

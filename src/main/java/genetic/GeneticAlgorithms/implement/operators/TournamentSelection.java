package genetic.GeneticAlgorithms.implement.operators;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import genetic.GeneticAlgorithms.core.Chromosome;
import genetic.GeneticAlgorithms.core.operators.SelectionOperator;
import genetic.GeneticAlgorithms.engine.GAEngineConfig;

public class TournamentSelection<T> implements SelectionOperator<T> {

    @Override
    public List<Chromosome<T>> select(List<Chromosome<T>> population, GAEngineConfig config) {
        List<Chromosome<T>> selectedParents = new ArrayList<>();
        Random rand = new Random();
        int tournamentSize = config.getTournamentSize();

        // Repeat selection until enough parents are chosen
        for (int i = 0; i < config.getNumParents(); i++) {
            List<Chromosome<T>> tournament = new ArrayList<>();

            // Randomly select individuals to form a tournament
            for (int j = 0; j < tournamentSize; j++) {
                Chromosome<T> randomChromosome = population.get(rand.nextInt(population.size()));
                tournament.add(randomChromosome);
            }

            // Select the fittest individual from the tournament
            Chromosome<T> best = tournament.get(0);
            for (Chromosome<T> c : tournament) {
                if (c.getFitness() > best.getFitness()) {
                    best = c;
                }
            }
            selectedParents.add(best.clone());
        }

        return selectedParents;
    }
}

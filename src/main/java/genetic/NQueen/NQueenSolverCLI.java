package genetic.NQueen;

import java.util.Scanner;

import genetic.GeneticAlgorithms.engine.GAEngineConfig;

public class NQueenSolverCLI {

    public void run() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== N-Queens Solver ===");
            System.out.println("1. Run with default parameters");
            System.out.println("2. Tune hyperparameters and run");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            int choice = getIntInput(scanner, 1, 3);

            switch (choice) {
                case 1:
                    runWithDefaults(scanner);
                    break;
                case 2:
                    runWithTuning(scanner);
                    break;
                case 3:
                    System.out.println("Exiting...");
                    return;
            }
        }
    }

    private void runWithDefaults(Scanner scanner) {
        System.out.print("Enter the number of queens (N): ");
        int N = getIntInput(scanner, 1, Integer.MAX_VALUE);

        NQueenSolver solver = new NQueenSolver(N);
        solver.solve();
        solver.printResults();
    }

    private void runWithTuning(Scanner scanner) {
        System.out.print("Enter the number of queens (N): ");
        int N = getIntInput(scanner, 1, Integer.MAX_VALUE);

        GAEngineConfig config = new GAEngineConfig();

        System.out.print("Enter population size (default: 200): ");
        config.setPopulationSize(getIntInput(scanner, 2, Integer.MAX_VALUE, 200));

        System.out.print("Enter crossover probability (0.0-1.0, default: 0.85): ");
        config.setCrossoverProbability(getDoubleInput(scanner, 0.0, 1.0, 0.85));

        System.out.print("Enter mutation probability (0.0-1.0, default: 0.15): ");
        config.setMutationProbability(getDoubleInput(scanner, 0.0, 1.0, 0.15));

        System.out.print("Enter tournament size (default: 5): ");
        config.setTournamentSize(getIntInput(scanner, 2, Integer.MAX_VALUE, 5));

        System.out.print("Enter max generations (default: 1000): ");
        int maxGenerations = getIntInput(scanner, 1, Integer.MAX_VALUE, 1000);

        System.out.print("Enter fitness threshold (e.g., 0.0 for a perfect solution, default: 0.0): ");
        double fitnessThreshold = getDoubleInput(scanner, 0.0, Double.MAX_VALUE, 0.0);

        NQueenSolver solver = new NQueenSolver(N, config);
        solver.solve(maxGenerations, fitnessThreshold);
        solver.printResults();
    }

    private int getIntInput(Scanner scanner, int min, int max) {
        return getIntInput(scanner, min, max, null);
    }

    private int getIntInput(Scanner scanner, int min, int max, Integer defaultValue) {
        while (true) {
            String input = scanner.nextLine();
            if (input.isEmpty() && defaultValue != null) {
                return defaultValue;
            }
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                } else {
                    System.out.print("Invalid input. Please enter a number between " + min + " and " + max + ": ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid integer: ");
            }
        }
    }

    private double getDoubleInput(Scanner scanner, double min, double max, Double defaultValue) {
        while (true) {
            String input = scanner.nextLine();
            if (input.isEmpty() && defaultValue != null) {
                return defaultValue;
            }
            try {
                double value = Double.parseDouble(input);
                if (value >= min && value <= max) {
                    return value;
                } else {
                    System.out.print("Invalid input. Please enter a number between " + min + " and " + max + ": ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a valid number: ");
            }
        }
    }
}


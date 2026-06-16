import fuzzylogic.Demo;
import genetic.NQueen.NQueenSolverCLI;
import neuralnetwork.Iris.IrisDemo;

import java.util.Scanner;

public class MainMenu {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            printMainMenu();
            int choice = getUserChoice(0, 3);

            switch (choice) {
                case 1:
                    runPhase1();
                    break;

                case 2:
                    runPhase2();
                    break;

                case 3:
                    runPhase3();
                    break;

                case 0:
                    System.out.println("Exiting system. Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void printMainMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                 MAIN PROJECT MENU");
        System.out.println("=".repeat(60));
        System.out.println("1. Run Phase 1 (Genetic Algorithms / N-Queen)");
        System.out.println("2. Run Phase 2 (Football Fuzzy Logic System)");
        System.out.println("3. Run Phase 3 (Neural Networks / Iris Classification)");
        System.out.println("0. Exit");
        System.out.println("=".repeat(60));
        System.out.print("Choose an option: ");
    }

    private static int getUserChoice(int min, int max) {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                int value = Integer.parseInt(input);

                if (value >= min && value <= max)
                    return value;

                System.out.print("Enter a valid number (" + min + " - " + max + "): ");
            } catch (Exception ignored) {
                System.out.print("Enter a valid number (" + min + " - " + max + "): ");
            }
        }
    }

    private static void runPhase1() {
        System.out.println("\nLaunching Phase 1...");
        NQueenSolverCLI cli = new NQueenSolverCLI();
        cli.run();
    }

    private static void runPhase2() {
        System.out.println("\nLaunching Phase 2...");
        Demo.main(null);
    }

    private static void runPhase3() {
        System.out.println("\nLaunching Phase 3 (Neural Networks - Iris)...");
        IrisDemo.main(null);
    }
}
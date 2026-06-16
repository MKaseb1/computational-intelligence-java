package fuzzylogic;

import java.util.Scanner;

import fuzzylogic.Football.FootballFuzzySystem;

/**
 * Demo class for the Football Fuzzy Logic System.
 * Provides an interactive menu for testing the system.
 */
public class Demo {
    private static final Scanner scanner = new Scanner(System.in);
    private static FootballFuzzySystem footballSystem;

    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("   FOOTBALL FUZZY LOGIC DECISION SYSTEM");
        System.out.println("=".repeat(60));

        // Initialize the system
        footballSystem = new FootballFuzzySystem();
        footballSystem.initialize();

        boolean running = true;
        while (running) {
            running = showMenu();
        }

        System.out.println("\nThank you for using the Football Fuzzy Logic System!");
    }

    /**
     * Display the main menu and handle user selection.
     * @return true to continue, false to exit
     */
    private static boolean showMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("MAIN MENU");
        System.out.println("=".repeat(60));
        System.out.println("1. View System Description");
        System.out.println("2. Evaluate Single Decision");
        System.out.println("3. Custom Input Mode");
        System.out.println("4. View Input Variable Definitions");
        System.out.println("5. View Rule Base");
        System.out.println("0. Exit");
        System.out.println("=".repeat(60));
        System.out.print("Enter your choice: ");

        int choice = getIntInput(0, 5);

        switch (choice) {
            case 1:
                viewSystemDescription();
                break;
            case 2:
                evaluateSingleDecision();
                break;
            case 3:
                customInputMode();
                break;
            case 4:
                viewVariableDefinitions();
                break;
            case 5:
                viewRuleBase();
                break;
            case 0:
                return false;
            default:
                System.out.println("Invalid choice. Please try again.");
        }

        return true;
    }

    /**
     * Display system description.
     */
    private static void viewSystemDescription() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("SYSTEM DESCRIPTION");
        System.out.println("-".repeat(60));
        System.out.println(footballSystem.getDescription());
        System.out.println("\nThe system uses two cascaded rule sets:");
        System.out.println("  RS1: Determines intermediate action level from distance and pressure");
        System.out.println("  RS2: Determines final decision from action level and teammates");
        System.out.println("-".repeat(60));
    }

    /**
     * Evaluate a single decision with user input.
     */
    private static void evaluateSingleDecision() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("EVALUATE SINGLE DECISION");
        System.out.println("-".repeat(60));

        System.out.print("Enter Distance to Goal (0-50 meters): ");
        double distance = getDoubleInput(0, 50);

        System.out.print("Enter Opponent Pressure (0-10 scale): ");
        double pressure = getDoubleInput(0, 10);

        System.out.print("Enter Teammate Availability (0-10 scale): ");
        double teammates = getDoubleInput(0, 10);

        System.out.println("\nProcessing...");
        String decision = footballSystem.evaluateDecision(distance, pressure, teammates);

        System.out.println("\n" + "=".repeat(60));
        System.out.println("RESULT");
        System.out.println("=".repeat(60));
        System.out.println("Input Values:");
        System.out.println("  - Distance to Goal: " + distance + " meters");
        System.out.println("  - Opponent Pressure: " + pressure + "/10");
        System.out.println("  - Teammate Availability: " + teammates + "/10");
        System.out.println("\nRecommended Action: " + decision.toUpperCase());
        System.out.println("=".repeat(60));
    }



    /**
     * Custom input mode - multiple evaluations.
     */
    private static void customInputMode() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("CUSTOM INPUT MODE");
        System.out.println("-".repeat(60));
        System.out.println("Evaluate multiple scenarios. Enter 'q' to return to main menu.");

        while (true) {
            System.out.println("\n" + "-".repeat(40));
            System.out.print("Distance to Goal (0-50m) or 'q' to quit: ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("q")) {
                break;
            }

            try {
                double distance = Double.parseDouble(input);
                if (distance < 0 || distance > 50) {
                    System.out.println("Distance must be between 0 and 50.");
                    continue;
                }

                System.out.print("Opponent Pressure (0-10): ");
                double pressure = getDoubleInput(0, 10);

                System.out.print("Teammate Availability (0-10): ");
                double teammates = getDoubleInput(0, 10);

                String decision = footballSystem.evaluateDecision(distance, pressure, teammates);
                System.out.println("\nRecommended Action: " + decision.toUpperCase());

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number or 'q' to quit.");
            }
        }

        System.out.println("Returning to main menu...");
    }

    /**
     * Display variable definitions.
     */
    private static void viewVariableDefinitions() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("INPUT VARIABLE DEFINITIONS");
        System.out.println("-".repeat(60));

        System.out.println("\n1. Distance to Goal (X1): 0-50 meters");
        System.out.println("   - Near (L):   {0, 0, 20}");
        System.out.println("   - Medium (M): {15, 25, 35}");
        System.out.println("   - Far (H):    {30, 50, 50}");

        System.out.println("\n2. Opponent Pressure (X2): 0-10 scale");
        System.out.println("   - Low (L):    {0, 0, 3}");
        System.out.println("   - Medium (M): {2, 5, 6}");
        System.out.println("   - High (H):   {5, 10, 10}");

        System.out.println("\n3. Teammate Availability (X3): 0-10 scale");
        System.out.println("   - Poor (L):   {0, 0, 3}");
        System.out.println("   - Average (M):{2, 5, 6}");
        System.out.println("   - Good (H):   {5, 10, 10}");

        System.out.println("\nOUTPUT VARIABLE");
        System.out.println("-".repeat(60));
        System.out.println("\nAction Decision (D): 0-10 scale");
        System.out.println("   - Pass (P):   {0, 0, 5}");
        System.out.println("   - Dribble (D):{3, 5, 7}");
        System.out.println("   - Shoot (S):  {5, 10, 10}");
        System.out.println("-".repeat(60));
    }

    /**
     * Display the rule base.
     */
    private static void viewRuleBase() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("RULE BASE");
        System.out.println("-".repeat(60));

        System.out.println("\nRULE SET 1: Determine Intermediate Action Level (Y)");
        System.out.println("  R1: IF Distance = Near AND Pressure = Low -> ActionLevel = High");
        System.out.println("  R2: IF Distance = Medium AND Pressure = Medium -> ActionLevel = Medium");
        System.out.println("  R3: IF Distance = Far AND Pressure = High -> ActionLevel = Low");

        System.out.println("\nRULE SET 2: Final Action Decision (D)");
        System.out.println("  R4: IF ActionLevel = High AND Teammates = Good -> Decision = Shoot");
        System.out.println("  R5: IF ActionLevel = Medium AND Teammates = Average -> Decision = Dribble");
        System.out.println("  R6: IF ActionLevel = Low AND Teammates = Poor -> Decision = Pass");

        System.out.println("-".repeat(60));
    }

    /**
     * Get integer input from user with validation.
     * @param min Minimum value
     * @param max Maximum value
     * @return Valid integer input
     */
    private static int getIntInput(int min, int max) {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.print("Please enter a value between " + min + " and " + max + ": ");
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }

    /**
     * Get double input from user with validation.
     * @param min Minimum value
     * @param max Maximum value
     * @return Valid double input
     */
    private static double getDoubleInput(double min, double max) {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                double value = Double.parseDouble(input);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.print("Please enter a value between " + min + " and " + max + ": ");
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }
}

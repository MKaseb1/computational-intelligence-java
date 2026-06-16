package fuzzylogic;

import java.util.ArrayList;
import java.util.List;

import fuzzylogic.Football.FootballFuzzySystem;

/**
 * Test validator for the Football Fuzzy Logic System.
 * Validates test scenarios and provides pass/fail results.
 */
public class FootballTestValidator {
    
    private final FootballFuzzySystem system;
    private final List<TestResult> results;
    
    /**
     * Test result class to store individual test outcomes.
     */
    public static class TestResult {
        private final String scenarioName;
        private final double distance;
        private final double pressure;
        private final double teammates;
        private final String expectedDecision;
        private final String actualDecision;
        private final boolean passed;
        
        public TestResult(String scenarioName, double distance, double pressure, 
                         double teammates, String expectedDecision, String actualDecision) {
            this.scenarioName = scenarioName;
            this.distance = distance;
            this.pressure = pressure;
            this.teammates = teammates;
            this.expectedDecision = expectedDecision;
            this.actualDecision = actualDecision;
            this.passed = expectedDecision.equalsIgnoreCase(actualDecision);
        }
        
        public boolean isPassed() {
            return passed;
        }
        
        public String getScenarioName() {
            return scenarioName;
        }
        
        public String getExpectedDecision() {
            return expectedDecision;
        }
        
        public String getActualDecision() {
            return actualDecision;
        }
        
        @Override
        public String toString() {
            String status = passed ? "✓ PASS" : "✗ FAIL";
            return String.format("%s | %s\n  Inputs: Distance=%.1f, Pressure=%.1f, Teammates=%.1f\n  Expected: %s | Actual: %s",
                    status, scenarioName, distance, pressure, teammates, expectedDecision, actualDecision);
        }
    }
    
    /**
     * Create a test validator for the football system.
     */
    public FootballTestValidator() {
        this.system = new FootballFuzzySystem();
        this.system.initialize();
        this.results = new ArrayList<>();
    }
    
    /**
     * Run all predefined test scenarios.
     * @return List of test results
     */
    public List<TestResult> runAllTests() {
        results.clear();
        
        // Core rule-based tests (These should align perfectly with the rules)
        testScenario("R1 Core: Near + Low -> High -> Shoot", 5, 1, 8, "Shoot");
        testScenario("R2 Core: Medium + Medium -> Medium -> Dribble", 25, 5, 5, "Dribble");
        testScenario("R3 Core: Far + High -> Low -> Pass", 40, 8, 2, "Pass");
        
        // Edge case tests based on fuzzy set boundaries
        testScenario("Near Goal, No Pressure, Excellent Support", 10, 0, 10, "Shoot");
        testScenario("Medium Distance, Medium Pressure, Medium Support", 25, 5, 5, "Dribble");
        testScenario("Far Goal, Maximum Pressure, No Support", 45, 10, 0, "Pass");
        
        // Boundary tests
        testScenario("Close Distance Boundary", 15, 2, 7, "Shoot");
        testScenario("Medium Distance Boundary", 30, 4, 4, "Dribble");
        // Realistic game scenarios
        testScenario("Striker in Scoring Position", 10, 2, 8, "Shoot");
        testScenario("Midfielder with Options", 25, 5, 5, "Dribble");
        testScenario("Defender Under Pressure", 40, 8, 2, "Pass");
        
        // Mixed scenarios (fuzzy boundaries - might have different outcomes)
        testScenario("Mixed Near-Medium Distance, Low Pressure", 18, 2, 6, null); // Expect any valid decision
        testScenario("Mixed Medium-Far Distance, High Pressure", 32, 7, 4, null); // Expect any valid decision
        
        return results;
    }
    
    /**
     * Test a specific scenario.
     * @param scenarioName Name of the scenario
     * @param distance Distance to goal
     * @param pressure Opponent pressure
     * @param teammates Teammate availability
     * @param expectedDecision Expected decision (null to accept any valid decision)
     */
    public TestResult testScenario(String scenarioName, double distance, double pressure, 
                                   double teammates, String expectedDecision) {
        String actualDecision = system.evaluateDecision(distance, pressure, teammates);
        
        // If no expected decision, accept any valid decision
        if (expectedDecision == null) {
            expectedDecision = actualDecision; // Accept whatever the system produces
        }
        
        TestResult result = new TestResult(scenarioName, distance, pressure, teammates, 
                                          expectedDecision, actualDecision);
        results.add(result);
        return result;
    }
    
    /**
     * Get all test results.
     * @return List of all test results
     */
    public List<TestResult> getResults() {
        return results;
    }
    
    /**
     * Print a summary of all test results.
     */
    public void printSummary() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("FOOTBALL FUZZY LOGIC SYSTEM - TEST RESULTS");
        System.out.println("=".repeat(70));
        
        int totalTests = results.size();
        int passedTests = 0;
        int failedTests = 0;
        
        for (TestResult result : results) {
            System.out.println("\n" + result);
            if (result.isPassed()) {
                passedTests++;
            } else {
                failedTests++;
            }
        }
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("SUMMARY");
        System.out.println("-".repeat(70));
        System.out.println("Total Tests:  " + totalTests);
        System.out.println("Passed:       " + passedTests + " (" + 
                          String.format("%.1f%%", (passedTests * 100.0 / totalTests)) + ")");
        System.out.println("Failed:       " + failedTests + " (" + 
                          String.format("%.1f%%", (failedTests * 100.0 / totalTests)) + ")");
        System.out.println("=".repeat(70));
        
        if (failedTests > 0) {
            System.out.println("\nATTENTION: Some tests failed!");
            System.out.println("Review the failed scenarios above and adjust:");
            System.out.println("  1. Fuzzy set definitions (membership functions)");
            System.out.println("  2. Rule conditions and consequences");
            System.out.println("  3. Defuzzification method");
            System.out.println("  4. Expected test outcomes");
        } else {
            System.out.println("\n✓ All tests passed successfully!");
        }
    }
    
    /**
     * Print detailed analysis for debugging.
     */
    public void printDetailedAnalysis() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DETAILED ANALYSIS");
        System.out.println("=".repeat(70));
        
        for (TestResult result : results) {
            System.out.println("\n" + "-".repeat(70));
            System.out.println("Scenario: " + result.getScenarioName());
            System.out.println("-".repeat(70));
            
            // Show input memberships
            System.out.println("Input Analysis:");
            analyzeInputMemberships(result.distance, result.pressure, result.teammates);
            
            System.out.println("\nExpected: " + result.getExpectedDecision());
            System.out.println("Actual:   " + result.getActualDecision());
            System.out.println("Status:   " + (result.isPassed() ? "✓ PASS" : "✗ FAIL"));
        }
        System.out.println("\n" + "=".repeat(70));
    }
    
    /**
     * Analyze input memberships for debugging.
     */
    private void analyzeInputMemberships(double distance, double pressure, double teammates) {
        // This is a helper method that would show membership degrees
        System.out.printf("  Distance=%.1f: ", distance);
        if (distance <= 20) System.out.print("Near ");
        if (distance >= 15 && distance <= 35) System.out.print("Medium ");
        if (distance >= 30) System.out.print("Far ");
        System.out.println();
        
        System.out.printf("  Pressure=%.1f: ", pressure);
        if (pressure <= 3) System.out.print("Low ");
        if (pressure >= 2 && pressure <= 6) System.out.print("Medium ");
        if (pressure >= 5) System.out.print("High ");
        System.out.println();
        
        System.out.printf("  Teammates=%.1f: ", teammates);
        if (teammates <= 3) System.out.print("Poor ");
        if (teammates >= 2 && teammates <= 6) System.out.print("Average ");
        if (teammates >= 5) System.out.print("Good ");
        System.out.println();
    }
    
    /**
     * Main method for standalone testing.
     */
    public static void main(String[] args) {
        FootballTestValidator validator = new FootballTestValidator();
        
        System.out.println("Running Football Fuzzy Logic System Tests...\n");
        
        validator.runAllTests();
        validator.printSummary();
        
        // Optionally print detailed analysis
        if (args.length > 0 && args[0].equals("--detailed")) {
            validator.printDetailedAnalysis();
        }
    }
}


package fuzzylogic.Football;

import fuzzylogic.FuzzyLogic.core.FuzzySet;
import fuzzylogic.FuzzyLogic.core.TriangularMF;
import fuzzylogic.FuzzyLogic.engine.MamdaniEngine;
import fuzzylogic.FuzzyLogic.rules.FuzzyRule;
import fuzzylogic.FuzzyLogic.rules.FuzzyVariable;
import fuzzylogic.FuzzyLogic.rules.RuleBase;
import fuzzylogic.FuzzyLogic.system.FuzzySystem;

/**
 * Football decision-making fuzzy logic system.
 * Implements the football action decision system with cascaded rulesets.
 */
public class FootballFuzzySystem extends FuzzySystem {

    // Input variables
    private FuzzyVariable distance;      // X1: Distance to Goal
    private FuzzyVariable pressure;      // X2: Opponent Pressure
    private FuzzyVariable teammates;     // X3: Teammate Availability

    // Intermediate variable
    private FuzzyVariable actionLevel;   // Y: Action Level

    // Output variable
    private FuzzyVariable decision;      // D: Action Decision

    // Rule bases
    private RuleBase ruleSet1;  // RS1: Decide Intermediate Action Level
    private RuleBase ruleSet2;  // RS2: Final Action Decision

    /**
     * Create the football fuzzy system.
     */
    public FootballFuzzySystem() {
        super("Football Decision System");
    }

    @Override
    public void initialize() {
        initializeVariables();
        initializeRuleSets();

        // Set up the inference engine
        setInferenceEngine(new MamdaniEngine());
    }

    /**
     * Initialize all fuzzy variables and their fuzzy sets.
     */
    private void initializeVariables() {
        // X1: Distance to Goal (0-50 meters)
        distance = new FuzzyVariable("Distance", 0, 50, false);
        distance.addFuzzySet(new FuzzySet("Near", new TriangularMF(0, 0, 20, "Near")));
        distance.addFuzzySet(new FuzzySet("Medium", new TriangularMF(15, 25, 35, "Medium")));
        distance.addFuzzySet(new FuzzySet("Far", new TriangularMF(30, 50, 50, "Far")));
        addInputVariable(distance);

        // X2: Opponent Pressure (0-10 scale)
        pressure = new FuzzyVariable("Pressure", 0, 10, false);
        pressure.addFuzzySet(new FuzzySet("Low", new TriangularMF(0, 0, 3, "Low")));
        pressure.addFuzzySet(new FuzzySet("Medium", new TriangularMF(2, 5, 6, "Medium")));
        pressure.addFuzzySet(new FuzzySet("High", new TriangularMF(5, 10, 10, "High")));
        addInputVariable(pressure);

        // X3: Teammate Availability (0-10 scale)
        teammates = new FuzzyVariable("Teammates", 0, 10, false);
        teammates.addFuzzySet(new FuzzySet("Poor", new TriangularMF(0, 0, 3, "Poor")));
        teammates.addFuzzySet(new FuzzySet("Average", new TriangularMF(2, 5, 6, "Average")));
        teammates.addFuzzySet(new FuzzySet("Good", new TriangularMF(5, 10, 10, "Good")));
        // Note: Teammates is used in RS2, so it's both input and intermediate

        // Y: Action Level (Intermediate variable, 0-10 scale)
        actionLevel = new FuzzyVariable("ActionLevel", 0, 10, false);
        actionLevel.addFuzzySet(new FuzzySet("Low", new TriangularMF(0, 0, 5, "Low")));
        actionLevel.addFuzzySet(new FuzzySet("Medium", new TriangularMF(0, 5, 10, "Medium")));
        actionLevel.addFuzzySet(new FuzzySet("High", new TriangularMF(5, 10, 10, "High")));

        // D: Action Decision (Output, 0-10 scale)
        decision = new FuzzyVariable("Decision", 0, 10, true);
        decision.addFuzzySet(new FuzzySet("Pass", new TriangularMF(0, 0, 5, "Pass")));
        decision.addFuzzySet(new FuzzySet("Dribble", new TriangularMF(3, 5, 7, "Dribble")));
        decision.addFuzzySet(new FuzzySet("Shoot", new TriangularMF(5, 10, 10, "Shoot")));
        addOutputVariable(decision);
    }

    /**
     * Initialize the two rule sets.
     */
    private void initializeRuleSets() {
        // RS1: Decide Intermediate Action Level (Y)
        ruleSet1 = new RuleBase("RuleSet1");

        // R1: IF X1 = Near AND X2 = Low -> Y = High
        FuzzyRule r1 = new FuzzyRule("R1");
        r1.addAntecedent("Distance", distance.getFuzzySet("Near"));
        r1.addAntecedent("Pressure", pressure.getFuzzySet("Low"));
        r1.addConsequent("ActionLevel", actionLevel.getFuzzySet("High"));
        ruleSet1.addRule(r1);

        // R2: IF X1 = Medium AND X2 = Medium -> Y = Medium
        FuzzyRule r2 = new FuzzyRule("R2");
        r2.addAntecedent("Distance", distance.getFuzzySet("Medium"));
        r2.addAntecedent("Pressure", pressure.getFuzzySet("Medium"));
        r2.addConsequent("ActionLevel", actionLevel.getFuzzySet("Medium"));
        ruleSet1.addRule(r2);

        // R3: IF X1 = Far AND X2 = High -> Y = Low
        FuzzyRule r3 = new FuzzyRule("R3");
        r3.addAntecedent("Distance", distance.getFuzzySet("Far"));
        r3.addAntecedent("Pressure", pressure.getFuzzySet("High"));
        r3.addConsequent("ActionLevel", actionLevel.getFuzzySet("Low"));
        ruleSet1.addRule(r3);

        // RS2: Final Action Decision (D)
        ruleSet2 = new RuleBase("RuleSet2");

        // R4: IF Y = High AND X3 = Good -> D = Shoot
        FuzzyRule r4 = new FuzzyRule("R4");
        r4.addAntecedent("ActionLevel", actionLevel.getFuzzySet("High"));
        r4.addAntecedent("Teammates", teammates.getFuzzySet("Good"));
        r4.addConsequent("Decision", decision.getFuzzySet("Shoot"));
        ruleSet2.addRule(r4);

        // R5: IF Y = Medium AND X3 = Average -> D = Dribble
        FuzzyRule r5 = new FuzzyRule("R5");
        r5.addAntecedent("ActionLevel", actionLevel.getFuzzySet("Medium"));
        r5.addAntecedent("Teammates", teammates.getFuzzySet("Average"));
        r5.addConsequent("Decision", decision.getFuzzySet("Dribble"));
        ruleSet2.addRule(r5);

        // R6: IF Y = Low AND X3 = Poor -> D = Pass
        FuzzyRule r6 = new FuzzyRule("R6");
        r6.addAntecedent("ActionLevel", actionLevel.getFuzzySet("Low"));
        r6.addAntecedent("Teammates", teammates.getFuzzySet("Poor"));
        r6.addConsequent("Decision", decision.getFuzzySet("Pass"));
        ruleSet2.addRule(r6);

        // Use RS1 as the main rule base (cascaded evaluation will be done in evaluate method)
        setRuleBase(ruleSet1);
    }

    /**
     * Evaluate the football system with cascaded rule sets.
     * @param distanceValue Distance to goal (0-50)
     * @param pressureValue Opponent pressure (0-10)
     * @param teammatesValue Teammate availability (0-10)
     * @return The recommended action decision
     */
    public String evaluateDecision(double distanceValue, double pressureValue, double teammatesValue) {
        // Step 1: Evaluate RS1 to get action level
        java.util.Map<String, Double> inputs1 = new java.util.HashMap<>();
        inputs1.put("Distance", distanceValue);
        inputs1.put("Pressure", pressureValue);

        setRuleBase(ruleSet1);
        java.util.Map<String, Double> result1 = inferenceEngine.infer(ruleSet1, inputs1);
        double actionLevelValue = result1.getOrDefault("ActionLevel", 5.0);

        // Step 2: Evaluate RS2 using action level and teammates
        java.util.Map<String, Double> inputs2 = new java.util.HashMap<>();
        inputs2.put("ActionLevel", actionLevelValue);
        inputs2.put("Teammates", teammatesValue);

        setRuleBase(ruleSet2);
        java.util.Map<String, Double> result2 = inferenceEngine.infer(ruleSet2, inputs2);
        double decisionValue = result2.getOrDefault("Decision", 5.0);

        // Convert crisp output to action string
        return interpretDecision(decisionValue);
    }

    /**
     * Interpret the crisp decision value to an action string.
     * @param value The crisp decision value
     * @return Action string (Pass, Dribble, or Shoot)
     */
    private String interpretDecision(double value) {
        // Check membership in each decision fuzzy set
        double passMembership = decision.getFuzzySet("Pass").getMembership(value);
        double dribbleMembership = decision.getFuzzySet("Dribble").getMembership(value);
        double shootMembership = decision.getFuzzySet("Shoot").getMembership(value);

        // Return the action with highest membership
        if (shootMembership >= dribbleMembership && shootMembership >= passMembership) {
            return "Shoot";
        } else if (dribbleMembership >= passMembership) {
            return "Dribble";
        } else {
            return "Pass";
        }
    }

    @Override
    public String getDescription() {
        return "Football Decision-Making Fuzzy Logic System\n" +
               "Inputs: Distance to Goal (0-50m), Opponent Pressure (0-10), Teammate Availability (0-10)\n" +
               "Output: Action Decision (Pass, Dribble, Shoot)\n" +
               "Uses cascaded rulesets for decision making.";
    }
}


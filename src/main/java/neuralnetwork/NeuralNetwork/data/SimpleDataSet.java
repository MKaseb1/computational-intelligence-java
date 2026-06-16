package neuralnetwork.NeuralNetwork.data;

import java.util.Arrays;

public class SimpleDataSet implements DataSet {

    private final double[][] inputs;
    private final double[][] targets;

    public SimpleDataSet(double[][] inputs, double[][] targets) {
        if (inputs.length != targets.length) {
            throw new IllegalArgumentException("Number of samples in inputs and targets must match");
        }
        this.inputs = inputs;
        this.targets = targets;
    }

    @Override
    public double[][] getInputs() {
        return inputs;
    }

    @Override
    public double[][] getTargets() {
        return targets;
    }

    public void print() {
        System.out.println("Inputs:");
        for (double[] row : inputs) {
            System.out.println(Arrays.toString(row));
        }

        System.out.println("Targets:");
        for (double[] row : targets) {
            System.out.println(Arrays.toString(row));
        }
    }
}

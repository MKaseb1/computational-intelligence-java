package neuralnetwork.NeuralNetwork.eval;

public interface Metric {
    double compute(int[] yTrue, int[] yPred);
}


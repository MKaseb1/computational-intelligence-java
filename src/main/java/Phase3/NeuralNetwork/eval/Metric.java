package Phase3.NeuralNetwork.eval;

public interface Metric {
    double compute(int[] yTrue, int[] yPred);
}


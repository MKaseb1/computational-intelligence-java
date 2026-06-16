package Phase3.NeuralNetwork.loss;

public interface LossFunction {

    double compute(double[][] yTrue, double[][] yPred);
    double[][] derivative(double[][] yTrue, double[][] yPred);
}

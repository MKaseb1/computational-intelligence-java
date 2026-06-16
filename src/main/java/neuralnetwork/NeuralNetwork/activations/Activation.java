package neuralnetwork.NeuralNetwork.activations;

public interface Activation {

    double[][] activate(double[][] z);

    double[][] derivative(double[][] z);
}
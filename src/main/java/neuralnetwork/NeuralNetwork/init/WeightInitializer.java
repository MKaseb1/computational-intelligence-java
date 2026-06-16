package neuralnetwork.NeuralNetwork.init;

public interface WeightInitializer {
    double[][] init(int rows, int cols);
}
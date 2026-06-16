package neuralnetwork.NeuralNetwork.data;

public interface DataSet {
    // Features
    double[][] getInputs();

    // Labels
    double[][] getTargets();
}
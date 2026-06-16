package Phase3.NeuralNetwork.data;

public interface DataSet {
    // Features
    double[][] getInputs();

    // Labels
    double[][] getTargets();
}
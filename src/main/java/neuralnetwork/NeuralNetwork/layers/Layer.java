package neuralnetwork.NeuralNetwork.layers;

public interface Layer {

    double[][] forward(double[][] input);
    double[][] backward(double[][] gradOutput, double learningRate);
}

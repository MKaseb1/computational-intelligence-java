package neuralnetwork.NeuralNetwork.layers;

import neuralnetwork.NeuralNetwork.activations.Activation;
import neuralnetwork.NeuralNetwork.init.RandomUniform;
import neuralnetwork.NeuralNetwork.init.WeightInitializer;
import neuralnetwork.NeuralNetwork.util.MatrixUtils;
import neuralnetwork.NeuralNetwork.util.ValidationUtils;

public class DenseLayer implements Layer {

    private double[][] weights;
    private double[][] biases;

    private double[][] lastInput;
    private double[][] lastZ;

    private final Activation activation;

    public double[][] getWeights() {
        return weights;
    }

    public double[][] getBiases() {
        return biases;
    }

    public double[][] getLastInput() {
        return lastInput;
    }

    public double[][] getLastZ() {
        return lastZ;
    }

    public Activation getActivation() {
        return activation;
    }

    public void updateWeights(double[][] adjustment) {

        ValidationUtils.checkInputNotNull(adjustment);
        ValidationUtils.checkSameDimension(adjustment, weights);
        this.weights = MatrixUtils.add(this.weights, adjustment);
    }

    public void updateBiases(double[][] adjustment) {

        ValidationUtils.checkInputNotNull(adjustment);
        ValidationUtils.checkSameDimension(adjustment, biases);
        this.biases = MatrixUtils.add(this.biases, adjustment);
    }

    public DenseLayer(int inputSize, int outputSize, Activation activation, WeightInitializer init) {

        if (inputSize <= 0 || outputSize <= 0) {
            throw new IllegalArgumentException("Input and output sizes must be positive integers");
        }
        if (activation == null) {
            throw new IllegalArgumentException("Activation function cannot be null");
        }
        if (init == null) {
            throw new IllegalArgumentException("Weight initializer cannot be null");
        }

        this.activation = activation;
        this.weights = init.init(inputSize, outputSize);
        this.biases = new double[1][outputSize];
    }

    public DenseLayer(int inputSize, int outputSize, Activation activation) {
        this(inputSize, outputSize, activation, new RandomUniform());
    }

    @Override
    public double[][] forward(double[][] input) {
        ValidationUtils.checkInputNotNull(input);
        this.lastInput = input;
        double[][] linearOutput = MatrixUtils.dotProduct(input, weights); // [32x4] · [4x10] => [32x10]
        double[][] z = MatrixUtils.addBias(linearOutput, biases);
        this.lastZ = z;
        return activation.activate(z);
    }

    @Override
    public double[][] backward(double[][] gradOutput, double learningRate) {

        if (learningRate <= 0) {
            throw new IllegalArgumentException("Learning rate must be positive");
        }

        int batchSize = gradOutput.length;

        double[][] activationGrad = activation.derivative(lastZ);

        double[][] dZ = MatrixUtils.elementWiseMultiply(gradOutput, activationGrad);

        double[][] inputT = MatrixUtils.transpose(lastInput);
        double[][] dW = MatrixUtils.dotProduct(inputT, dZ);

        double[][] dB = new double[1][dZ[0].length];
        for (int i = 0; i < dZ.length; i++)
            for (int j = 0; j < dZ[0].length; j++)
                dB[0][j] += dZ[i][j];
        for (int i = 0; i < dW.length; i++)
            for (int j = 0; j < dW[0].length; j++)
                dW[i][j] /= batchSize;

        for (int j = 0; j < dB[0].length; j++)
            dB[0][j] /= batchSize;

        updateWeights(MatrixUtils.scalarMultiply(dW, -learningRate));
        updateBiases(MatrixUtils.scalarMultiply(dB, -learningRate));
        double[][] weightsT = MatrixUtils.transpose(weights);
        return MatrixUtils.dotProduct(dZ, weightsT);

    }

}
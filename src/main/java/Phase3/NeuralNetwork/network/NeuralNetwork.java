package Phase3.NeuralNetwork.network;

import Phase3.NeuralNetwork.data.DataSet;
import Phase3.NeuralNetwork.layers.Layer;
import Phase3.NeuralNetwork.loss.LossFunction;
import Phase3.NeuralNetwork.loss.MSE; // Default Loss
import Phase3.NeuralNetwork.training.Trainer; // Delegates training logic

import java.util.ArrayList;
import java.util.List;

public class NeuralNetwork {

    private List<Layer> layers;
    private LossFunction lossFunction;

    public NeuralNetwork() {
        this.layers = new ArrayList<>();
        this.lossFunction = new MSE();
    }

    public void addLayer(Layer layer) {
        layers.add(layer);
    }

    public void setLossFunction(LossFunction lossFunction) {
        this.lossFunction = lossFunction;
    }

    public List<Layer> getLayers() {
        return layers;
    }

    public LossFunction getLossFunction() {
        return lossFunction;
    }

    public double[][] predict(double[][] input) {
        double[][] output = input;
        for (Layer layer : layers) {
            output = layer.forward(output);
        }
        return output;
    }

    public List<double[][]> predictWithIntermediates(double[][] input) {
        List<double[][]> activations = new ArrayList<>();
        double[][] output = input;
        activations.add(output);

        for (Layer layer : layers) {
            output = layer.forward(output);
            activations.add(output);
        }
        return activations;
    }

    public void train(DataSet data, int epochs, double learningRate) {
        Trainer trainer = new Trainer();
        trainer.train(this, data, epochs, learningRate, 32);
    }

    public void train(DataSet data, int epochs, double learningRate, int batchSize) {
        Trainer trainer = new Trainer();
        trainer.train(this, data, epochs, learningRate, batchSize);
    }

    public void train(DataSet data, int epochs, double learningRate, long randomSeed) {
        Trainer trainer = new Trainer(randomSeed);
        trainer.train(this, data, epochs, learningRate, 32);
    }

    public void train(DataSet data, int epochs, double learningRate, int batchSize, long randomSeed) {
        Trainer trainer = new Trainer(randomSeed);
        trainer.train(this, data, epochs, learningRate, batchSize);
    }

    public double evaluate(DataSet data) {
        double[][] predictions = predict(data.getInputs());
        double[][] targets = data.getTargets();

        int correct = 0;
        for (int i = 0; i < predictions.length; i++) {
            int predIdx = argMax(predictions[i]);
            int targetIdx = argMax(targets[i]);
            if (predIdx == targetIdx) correct++;
        }
        return (double) correct / predictions.length;
    }

    private int argMax(double[] array) {
        int maxIdx = 0;
        for (int i = 1; i < array.length; i++) {
            if (array[i] > array[maxIdx]) maxIdx = i;
        }
        return maxIdx;
    }
}
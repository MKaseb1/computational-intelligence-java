package neuralnetwork.NeuralNetwork.training;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import neuralnetwork.NeuralNetwork.data.DataSet;
import neuralnetwork.NeuralNetwork.network.NeuralNetwork;

public class Trainer {
    private final Long randomSeed;

    public Trainer() {
        this.randomSeed = null;
    }

    public Trainer(long randomSeed) {
        this.randomSeed = randomSeed;
    }

    public void train(NeuralNetwork network, DataSet data, int epochs, double learningRate, int batchSize) {
        int nSamples = data.getInputs().length;

        List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < nSamples; i++)
            indices.add(i);

        Random random = randomSeed != null ? new Random(randomSeed) : null;

        for (int epoch = 0; epoch < epochs; epoch++) {
            if (random != null) {
                Collections.shuffle(indices, random);
            } else {
                Collections.shuffle(indices);
            }

            double epochLoss = 0.0;

            for (int i = 0; i < nSamples; i += batchSize) {
                int end = Math.min(i + batchSize, nSamples);

                double[][] batchX = new double[end - i][data.getInputs()[0].length];
                double[][] batchY = new double[end - i][data.getTargets()[0].length];
                for (int j = i; j < end; j++) {
                    batchX[j - i] = data.getInputs()[indices.get(j)];
                    batchY[j - i] = data.getTargets()[indices.get(j)];
                }

                double[][] predictions = network.predict(batchX);

                double loss = network.getLossFunction().compute(batchY, predictions);
                epochLoss += loss;

                double[][] lossGrad = network.getLossFunction().derivative(batchY, predictions);

                for (int l = network.getLayers().size() - 1; l >= 0; l--) {
                    lossGrad = network.getLayers().get(l).backward(lossGrad, learningRate);
                }
            }

            epochLoss /= (nSamples / batchSize);
            if ((epoch + 1) % 50 == 0 || epoch == 0 || epoch == epochs - 1) {
                System.out.println("Epoch " + (epoch + 1) + " | Loss = " + epochLoss);
            }
        }

        System.out.println("Training completed!");
    }
}

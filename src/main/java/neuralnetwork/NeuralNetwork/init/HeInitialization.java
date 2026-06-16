package neuralnetwork.NeuralNetwork.init;

import java.util.Random;

public class HeInitialization implements WeightInitializer {
    private final Random random;

    public HeInitialization() {
        this.random = new Random();
    }

    public HeInitialization(long seed) {
        this.random = new Random(seed);
    }

    @Override
    public double[][] init(int inputs, int outputs) {
        double stdDev = Math.sqrt(2.0 / inputs);

        double[][] weights = new double[inputs][outputs];
        for (int i = 0; i < inputs; i++) {
            for (int j = 0; j < outputs; j++) {
                weights[i][j] = random.nextGaussian() * stdDev;
            }
        }
        return weights;
    }
}
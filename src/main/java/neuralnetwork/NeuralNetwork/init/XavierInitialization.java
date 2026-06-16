package neuralnetwork.NeuralNetwork.init;

import java.util.Random;

public class XavierInitialization implements WeightInitializer {
    private final Random random;

    public XavierInitialization() {
        this.random = new Random();
    }

    public XavierInitialization(long seed) {
        this.random = new Random(seed);
    }

    @Override
    public double[][] init(int inputs, int outputs) {
        double limit = Math.sqrt(6.0 / (inputs + outputs));

        double[][] weights = new double[inputs][outputs];
        for (int i = 0; i < inputs; i++) {
            for (int j = 0; j < outputs; j++) {
                weights[i][j] = -limit + (random.nextDouble() * (2 * limit));
            }
        }
        return weights;
    }
}
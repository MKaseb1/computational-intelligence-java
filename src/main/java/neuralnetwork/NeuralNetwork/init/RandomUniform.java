package neuralnetwork.NeuralNetwork.init;

import java.util.Random;

public class RandomUniform implements WeightInitializer {

    private final Random random;

    public RandomUniform() {
        this.random = new Random();
    }

    public RandomUniform(long seed) {
        this.random = new Random(seed);
    }

    @Override
    public double[][] init(int rows, int cols) {
        double[][] matrix = new double[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = random.nextDouble() - 0.5;
            }
        }
        return matrix;
    }
}
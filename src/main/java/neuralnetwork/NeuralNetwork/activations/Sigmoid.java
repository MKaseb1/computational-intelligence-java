package neuralnetwork.NeuralNetwork.activations;

public class Sigmoid implements Activation {

    @Override
    public double[][] activate(double[][] z) {
        int rows = z.length;
        int cols = z[0].length;
        double[][] res = new double[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                // 1 / (1 + e^-x)
                res[i][j] = 1.0 / (1.0 + Math.exp(-z[i][j]));
            }
        }
        return res;
    }

    @Override
    public double[][] derivative(double[][] z) {
        int rows = z.length;
        int cols = z[0].length;
        double[][] res = new double[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                double sig = 1.0 / (1.0 + Math.exp(-z[i][j]));
                // sig * (1 - sig)
                res[i][j] = sig * (1 - sig);
            }
        }
        return res;
    }
}
package neuralnetwork.NeuralNetwork.activations;

public class Tanh implements Activation {

    @Override
    public double[][] activate(double[][] z) {
        int rows = z.length;
        int cols = z[0].length;
        double[][] res = new double[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                res[i][j] = Math.tanh(z[i][j]);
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
                double t = Math.tanh(z[i][j]);
                // 1 - tanh^2
                res[i][j] = 1 - (t * t);
            }
        }
        return res;
    }
}
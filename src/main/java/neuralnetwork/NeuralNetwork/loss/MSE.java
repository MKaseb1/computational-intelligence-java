package neuralnetwork.NeuralNetwork.loss;

public class MSE implements LossFunction {

    @Override
    public double compute(double[][] yTrue, double[][] yPred) {
        double sum = 0.0;
        int n = yTrue.length;
        int m = yTrue[0].length;

        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                sum += Math.pow(yTrue[i][j] - yPred[i][j], 2);

        return sum / n;
    }

    @Override
    public double[][] derivative(double[][] yTrue, double[][] yPred) {
        int n = yTrue.length;
        int m = yTrue[0].length;

        double[][] grad = new double[n][m];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                grad[i][j] = 2 * (yPred[i][j] - yTrue[i][j]) / n;

        return grad;
    }
}

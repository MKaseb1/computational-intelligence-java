package neuralnetwork.NeuralNetwork.loss;

public class CrossEntropy implements LossFunction {

    private static final double EPS = 1e-9;

    @Override
    public double compute(double[][] yTrue, double[][] yPred) {
        double loss = 0.0;
        int n = yTrue.length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < yTrue[0].length; j++) {
                loss += -yTrue[i][j] * Math.log(yPred[i][j] + EPS);
            }
        }

        return loss / n;
    }

    @Override
    public double[][] derivative(double[][] yTrue, double[][] yPred) {
        int n = yTrue.length;
        int m = yTrue[0].length;

        double[][] grad = new double[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                grad[i][j] = -(yTrue[i][j] / (yPred[i][j] + EPS)) / n;
            }
        }

        return grad;
    }
}

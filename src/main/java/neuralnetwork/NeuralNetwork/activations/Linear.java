package neuralnetwork.NeuralNetwork.activations;

public class Linear implements Activation {

    @Override
    public double[][] activate(double[][] z) {
        return z;
    }

    @Override
    public double[][] derivative(double[][] z) {
        int rows = z.length;
        int cols = z[0].length;
        double[][] res = new double[rows][cols];

        for(int i=0; i<rows; i++) {
            for(int j=0; j<cols; j++) {
                res[i][j] = 1.0;
            }
        }
        return res;
    }
}
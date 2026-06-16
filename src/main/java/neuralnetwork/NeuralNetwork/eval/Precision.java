package neuralnetwork.NeuralNetwork.eval;

public class Precision implements Metric {

    private final int positiveClass;

    public Precision(int positiveClass) {
        this.positiveClass = positiveClass;
    }

    @Override
    public double compute(int[] yTrue, int[] yPred) {
        int tp = 0;
        int fp = 0;

        for (int i = 0; i < yTrue.length; i++) {
            if (yPred[i] == positiveClass) {
                if (yTrue[i] == positiveClass) tp++;
                else fp++;
            }
        }

        return tp + fp == 0 ? 0 : (double) tp / (tp + fp);
    }
}

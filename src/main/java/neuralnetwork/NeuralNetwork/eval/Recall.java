package neuralnetwork.NeuralNetwork.eval;

public class Recall implements Metric {

    private final int positiveClass;

    public Recall(int positiveClass) {
        this.positiveClass = positiveClass;
    }

    @Override
    public double compute(int[] yTrue, int[] yPred) {
        int tp = 0;
        int fn = 0;

        for (int i = 0; i < yTrue.length; i++) {
            if (yTrue[i] == positiveClass) {
                if (yPred[i] == positiveClass) tp++;
                else fn++;
            }
        }

        return tp + fn == 0 ? 0 : (double) tp / (tp + fn);
    }
}

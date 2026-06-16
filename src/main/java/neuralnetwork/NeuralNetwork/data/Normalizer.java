package neuralnetwork.NeuralNetwork.data;

public class Normalizer {

    public static void minMaxScale(DataSet data) {
        double[][] inputs = data.getInputs();
        if (inputs.length == 0) return;

        int numFeatures = inputs[0].length;

        double[] min = new double[numFeatures];
        double[] max = new double[numFeatures];

        for (int j = 0; j < numFeatures; j++) {
            min[j] = inputs[0][j];
            max[j] = inputs[0][j];
        }

        for (int i = 0; i < inputs.length; i++) {
            for (int j = 0; j < numFeatures; j++) {
                if (inputs[i][j] < min[j]) min[j] = inputs[i][j];
                if (inputs[i][j] > max[j]) max[j] = inputs[i][j];
            }
        }

        for (int i = 0; i < inputs.length; i++) {
            for (int j = 0; j < numFeatures; j++) {
                if (max[j] - min[j] != 0) {
                    inputs[i][j] = (inputs[i][j] - min[j]) / (max[j] - min[j]);
                } else {
                    inputs[i][j] = 0.0;
                }
            }
        }
    }


    public static void zScoreNormalize(DataSet data) {
        double[][] inputs = data.getInputs();
        if (inputs.length == 0) return;

        int numFeatures = inputs[0].length;
        int numSamples = inputs.length;

        double[] mean = new double[numFeatures];
        double[] std = new double[numFeatures];

        for (int j = 0; j < numFeatures; j++) {
            double sum = 0.0;
            for (int i = 0; i < numSamples; i++) {
                sum += inputs[i][j];
            }
            mean[j] = sum / numSamples;
        }

        for (int j = 0; j < numFeatures; j++) {
            double sumSq = 0.0;
            for (int i = 0; i < numSamples; i++) {
                sumSq += Math.pow(inputs[i][j] - mean[j], 2);
            }
            std[j] = Math.sqrt(sumSq / numSamples);
        }

        for (int i = 0; i < numSamples; i++) {
            for (int j = 0; j < numFeatures; j++) {
                if (std[j] != 0) {
                    inputs[i][j] = (inputs[i][j] - mean[j]) / std[j];
                } else {
                    inputs[i][j] = 0.0;
                }
            }
        }
    }
}
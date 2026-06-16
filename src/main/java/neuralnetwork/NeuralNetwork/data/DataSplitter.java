package neuralnetwork.NeuralNetwork.data;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class DataSplitter {

    private DataSet trainingSet;
    private DataSet testingSet;
    private final Long randomState;

    public DataSplitter() {
        this.randomState = null;
    }

    public DataSplitter(long randomState) {
        this.randomState = randomState;
    }

    public void split(DataSet data, double trainRatio) {
        double[][] inputs = data.getInputs();
        double[][] targets = data.getTargets();
        int totalSamples = inputs.length;

        List<Integer> indices = new ArrayList<>();
        for (int i = 0; i < totalSamples; i++) {
            indices.add(i);
        }

        if (randomState != null) {
            Collections.shuffle(indices, new Random(randomState));
        } else {
            Collections.shuffle(indices);
        }

        int trainSize = (int) (totalSamples * trainRatio);
        int testSize = totalSamples - trainSize;

        double[][] trainInputs = new double[trainSize][];
        double[][] trainTargets = new double[trainSize][];
        double[][] testInputs = new double[testSize][];
        double[][] testTargets = new double[testSize][];

        for (int i = 0; i < trainSize; i++) {
            int originalIndex = indices.get(i);
            trainInputs[i] = inputs[originalIndex];
            trainTargets[i] = targets[originalIndex];
        }

        for (int i = 0; i < testSize; i++) {
            int originalIndex = indices.get(trainSize + i);
            testInputs[i] = inputs[originalIndex];
            testTargets[i] = targets[originalIndex];
        }

        this.trainingSet = new SimpleDataSet(trainInputs, trainTargets);
        this.testingSet = new SimpleDataSet(testInputs, testTargets);
    }

    public DataSet getTrainingSet() {
        return trainingSet;
    }

    public DataSet getTestingSet() {
        return testingSet;
    }
}
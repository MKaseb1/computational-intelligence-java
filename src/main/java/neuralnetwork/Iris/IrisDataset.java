package neuralnetwork.Iris;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

import neuralnetwork.NeuralNetwork.data.DataSet;

public class IrisDataset implements DataSet {

    private double[][] inputs;
    private double[][] targets;

    public IrisDataset(String csvFilePath) {
        loadData(csvFilePath);
    }

    private void loadData(String filePath) {
        List<double[]> inputList = new ArrayList<>();
        List<double[]> targetList = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] values = line.split(",");

                double[] features = new double[4];
                for (int i = 0; i < 4; i++) {
                    features[i] = Double.parseDouble(values[i + 1]); // Skip index column
                }

                double[] label = getOneHotLabel(values[5]);

                inputList.add(features);
                targetList.add(label);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        inputs = inputList.toArray(new double[0][0]);
        targets = targetList.toArray(new double[0][0]);
    }

    private double[] getOneHotLabel(String species) {
        switch (species.trim()) {
            case "Iris-setosa": return new double[]{1, 0, 0};
            case "Iris-versicolor": return new double[]{0, 1, 0};
            case "Iris-virginica": return new double[]{0, 0, 1};
            default: return new double[]{0, 0, 0};
        }
    }

    @Override
    public double[][] getInputs() {
        return inputs;
    }

    @Override
    public double[][] getTargets() {
        return targets;
    }
}
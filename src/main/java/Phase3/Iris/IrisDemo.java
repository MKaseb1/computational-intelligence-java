package Phase3.Iris;

import Phase3.NeuralNetwork.activations.Sigmoid;
import Phase3.NeuralNetwork.activations.Tanh;
import Phase3.NeuralNetwork.data.DataSet;
import Phase3.NeuralNetwork.data.DataSplitter;
import Phase3.NeuralNetwork.data.Normalizer;
import Phase3.NeuralNetwork.init.XavierInitialization;
import Phase3.NeuralNetwork.layers.DenseLayer;
import Phase3.NeuralNetwork.loss.CrossEntropy;
import Phase3.NeuralNetwork.network.NeuralNetwork;

public class IrisDemo {
    public static void main(String[] args) {
        System.out.println("Loading data...");
        DataSet rawData = new IrisDataset("src/main/resources/Iris.csv");

        Normalizer.zScoreNormalize(rawData);

        DataSplitter splitter = new DataSplitter(123);
        splitter.split(rawData, 0.8); // 0.8 = 80% Train

        DataSet trainingSet = splitter.getTrainingSet();
        DataSet testingSet = splitter.getTestingSet();

        System.out.println("Data prepared. Training samples: " + trainingSet.getInputs().length);

        NeuralNetwork nn = new NeuralNetwork();
        nn.addLayer(new DenseLayer(4, 32, new Tanh(), new XavierInitialization(42)));     // First hidden layer: 32 neurons
        nn.addLayer(new DenseLayer(32, 16, new Tanh(), new XavierInitialization(43)));    // Second hidden layer: 16 neurons
        nn.addLayer(new DenseLayer(16, 3, new Sigmoid(), new XavierInitialization(44)));  // Output layer: 3 classes

        nn.setLossFunction(new CrossEntropy());

        System.out.println("Starting training...");
        nn.train(trainingSet, 4000, 0.005, 32,100);

        System.out.println("Evaluating model...");
        double accuracy = nn.evaluate(testingSet);
        System.out.println("Final Accuracy on Test Set: " + (accuracy * 100) + "%");
    }
}
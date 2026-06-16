package neuralnetwork.NeuralNetwork.util;

public class ValidationUtils {

    public static void checkMatrixDimensions(double[][] a, double[][] b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Matrices cannot be null for multiplication.");
        }

        if (a[0].length != b.length) {
            throw new IllegalArgumentException(
                    "Matrix Multiplication Mismatch: " +
                            "Matrix A Cols (" + a[0].length + ") != Matrix B Rows (" + b.length + ")"
            );
        }
    }

    public static void checkSameDimension(double[][] a, double[][] b) {
        if (a.length != b.length || a[0].length != b[0].length) {
            throw new IllegalArgumentException(
                    "Element-wise Operation Mismatch: " +
                            "[" + a.length + "x" + a[0].length + "] vs [" +
                            b.length + "x" + b[0].length + "]"
            );
        }
    }

    public static void checkInputNotNull(double[][] input) {
        if (input == null || input.length == 0) {
            throw new IllegalArgumentException("Input data is empty or null.");
        }
    }
}
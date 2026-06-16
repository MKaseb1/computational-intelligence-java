# computational-intelligence-java

Lightweight, from-scratch Java implementations of Genetic Algorithms, Fuzzy Logic systems, and feedforward Neural Networks — ideal for learning and experimentation.

Built with core Java and Maven, this repository is designed for learning, experimentation, and sharing as a public GitHub project.

---

## Features

### Genetic Algorithms

- Flexible chromosome support: binary, integer, and floating-point encodings
- Selection operators: Roulette Wheel, Tournament, Rank
- Crossover operators: Single-point, Multi-point, Uniform
- Mutation operators: Bit-flip, Swap, Gaussian, Non-uniform
- Custom fitness and stopping strategies for optimization problems

### Fuzzy Logic

- Membership functions: Triangular, Trapezoidal, Gaussian
- Mamdani and Sugeno inference engines
- Standard fuzzy operators: Min/Max, Product, Sum
- Defuzzification: Centroid and Mean of Maximum

### Neural Networks

- Fully connected feedforward MLP architecture
- Activation functions: Sigmoid, Tanh, ReLU, Linear
- Backpropagation training with configurable learning rate and batch size
- Iris dataset classification example included

---

## Repository structure

- `src/main/java/` — Java source code
- `src/main/resources/` — application resources (including `Iris.csv`)
- `pom.xml` — Maven build file and dependency configuration

---

## 🧩 Examples

This repository includes runnable examples for each major component:

- Genetic Algorithms: `genetic.Main` and `genetic.NQueen.NQueenSolverCLI` (N-Queens demo)
- Fuzzy Logic: `fuzzylogic.Demo` and `fuzzylogic.FootballTestValidator` (Football fuzzy system)
- Neural Networks (ANN): `neuralnetwork.Iris.IrisDemo` (Iris classification demo)

---

## Requirements

- Java 21 JDK
- Maven 3.8+ or later

---

## Build and run

1. Build the project:

```bash
mvn clean package
```

2. Run the main menu:

```bash
java -cp target/classes MainMenu
```

3. Run a specific phase directly:

```bash
java -cp target/classes genetic.Main
java -cp target/classes fuzzylogic.Demo
java -cp target/classes neuralnetwork.Iris.IrisDemo
```

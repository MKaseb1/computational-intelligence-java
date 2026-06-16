# computational-intelligence-java

Lightweight, from-scratch Java implementations of Genetic Algorithms, Fuzzy Logic systems, and feedforward Neural Networks — ideal for learning and experimentation.

Built with core Java and Maven, this repository is designed for learning, experimentation, and sharing as a public GitHub project.

---

## 🚀 Features

### 🧬 Genetic Algorithms

- Flexible chromosome support: binary, integer, and floating-point encodings
- Selection operators: Roulette Wheel, Tournament, Rank
- Crossover operators: Single-point, Multi-point, Uniform
- Mutation operators: Bit-flip, Swap, Gaussian, Non-uniform
- Custom fitness and stopping strategies for optimization problems

### 📐 Fuzzy Logic

- Membership functions: Triangular, Trapezoidal, Gaussian
- Mamdani and Sugeno inference engines
- Standard fuzzy operators: Min/Max, Product, Sum
- Defuzzification: Centroid and Mean of Maximum

### 🧠 Neural Networks

- Fully connected feedforward MLP architecture
- Activation functions: Sigmoid, Tanh, ReLU, Linear
- Backpropagation training with configurable learning rate and batch size
- Iris dataset classification example included

---

## 📁 Repository structure

- `src/main/java/` — Java source code
- `src/main/resources/` — application resources (including `Iris.csv`)
- `pom.xml` — Maven build file and dependency configuration

---

## 🛠️ Requirements

- Java 21 JDK
- Maven 3.8+ or later

---

## 🔧 Build and run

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
java -cp target/classes Phase1.Main
java -cp target/classes Phase2.Demo
java -cp target/classes Phase3.Iris.IrisDemo
```

---

## 📌 Notes

- The Iris classification demo reads `src/main/resources/Iris.csv`.
- The repository is intentionally dependency-free and does not require external libraries.

---

## 🤝 Contributing

Contributions are welcome! Feel free to open issues, submit bug fixes, or suggest improvements.

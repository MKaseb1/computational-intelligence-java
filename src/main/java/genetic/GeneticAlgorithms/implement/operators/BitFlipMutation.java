package genetic.GeneticAlgorithms.implement.operators;

import java.util.List;
import java.util.Random;

import genetic.GeneticAlgorithms.core.Chromosome;
import genetic.GeneticAlgorithms.core.operators.MutationOperator;
import genetic.GeneticAlgorithms.engine.GAEngineConfig;
import genetic.GeneticAlgorithms.implement.chromosomes.BinaryChromosome;
import genetic.GeneticAlgorithms.implement.chromosomes.IntegerChromosome;

public class BitFlipMutation implements MutationOperator<Integer> {

    @Override
    public void mutate(Chromosome<Integer> chromosome, GAEngineConfig config) {
        Random rand = new Random();

        // Case 1: Simple bit flip for BinaryChromosome (0 ↔ 1)
        if (chromosome instanceof BinaryChromosome) {
            List<Integer> genes = chromosome.getGenes();
            int geneIndex = rand.nextInt(genes.size());
            genes.set(geneIndex, 1 - genes.get(geneIndex));
            return;
        }

        // Case 2: Bit flip applied to IntegerChromosome via binary representation
        else if (chromosome instanceof IntegerChromosome) {
            List<Integer> genes = chromosome.getGenes();
            int geneIndex = rand.nextInt(genes.size());
            int value = genes.get(geneIndex);

            // Convert integer to binary to allow bit-level mutation
            String binary = Integer.toBinaryString(value);
            if (binary.length() == 0)
                binary = "0";
            char[] bits = binary.toCharArray();

            // Randomly flip one bit in the binary string
            int bitIndex = rand.nextInt(bits.length);
            bits[bitIndex] = (bits[bitIndex] == '0') ? '1' : '0';

            // Convert back to integer after mutation
            int newValue = Integer.parseInt(new String(bits), 2);
            genes.set(geneIndex, newValue);
            return;
        }

        // Case 3: Unsupported chromosome type
        else {
            throw new IllegalArgumentException(
                    "BitFlipMutation only supports BinaryChromosome and IntegerChromosome types."
            );
        }
    }
}


/** CS515 Project 5P 

File: HuffCoder.java

Name: Timothy (Tim) Rybecky

Section: 1

Date: 3/9/2023

Collaboration Declaration:

Lab Partner: <none>

Collaboration: <none>

*/
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Paths;
import java.nio.file.Path;

public class HuffCoder {
    int originalBits;
    int compressedBits;
    float compressionRatio;

    public void encode(String filename) throws IOException {

        Path path = Paths.get("src", "main", "input_files", filename);
        BufferedReader file = new BufferedReader(new FileReader(path.toFile()));

        // TO IMPLEMENT

        // Make sure to update the class values!
        initialCompressedBits();
        initialOriginalBits();

        int[] alphabetSize = new int[totalAlphabetValues()];
        int check = file.read();
        int checkValue = -1;

        for (int i = 0; check != checkValue; i++) {
            int lowercaseVal1 = Character.toLowerCase(check);
            if (lowercaseVal1 >= 'a' && lowercaseVal1 <= 'z') {
                int newBits = lowercaseVal1 - 97;
                alphabetSize[newBits]++;
            }
            check = file.read();
            originalBitsCalculations();
        }
        HuffTree tree = buildNewTree();
        tree.buildTree(totalAlphabet(), alphabetSize, totalAlphabetValues());
        file = new BufferedReader(new FileReader(path.toFile()));
        check = file.read();
        for (int i = 0; check != checkValue; i++) {
            int lowerCaseVal2 = Character.toLowerCase(check);
            if (lowerCaseVal2 >= 'a' && lowerCaseVal2 <= 'z') {
                compressedBits += tree.getCode((char) lowerCaseVal2).length();

            } else {
                compressedBits = compressedCalculations();
            }
            check = file.read();
        }
        compressionRatio = calculateBits();
    }

    private void encodeHelper(String filename) throws IOException {
        Path path = Paths.get("src", "main", "input_files", filename);
        BufferedReader file = new BufferedReader(new FileReader(path.toFile()));
        int[] alphabetSize = new int[totalAlphabetValues()];
        int check = file.read();
        int lowercaseVal1 = Character.toLowerCase(check);
        if (lowercaseVal1 > 'a' && lowercaseVal1 < 'z') {
            int newBits = lowercaseVal1 - 97;
            alphabetSize[newBits]++;
        }
        check = file.read();
        originalBits += 8;
    }

    private HuffTree buildNewTree() {
        HuffTree tree = new HuffTree();
        return tree;
    }

    private int originalBitsCalculations() {
        originalBits += 8;
        return originalBits;
    }

    private int compressedCalculations() {
        compressedBits += 8;
        return compressedBits;
    }

    private char[] totalAlphabet() {
        char[] alphabet = { 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r',
                's', 't', 'u', 'v', 'w', 'x', 'y', 'z' };
        return alphabet;
    }

    private float calculateBits() {
        compressionRatio = 100 * ((originalBits - compressedBits) / (float) originalBits);
        return compressionRatio;
    }

    private int totalAlphabetValues() {
        int alpha = 26;
        return alpha;

    }

    private int initialOriginalBits() {
        int size = 0;
        return size;
    }

    private int initialCompressedBits() {
        int bits = 0;
        return bits;
    }
}

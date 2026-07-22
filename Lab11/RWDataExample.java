import java.io.*;
import java.util.*;

public class RWDataExample {
    public static void main(String[] args) {

        String filename = "RWdata.txt";
        File file = new File(filename);

        try (FileWriter writer = new FileWriter(file)) {
            Random rand = new Random();
            for (int i = 0; i < 100; i++) {
                writer.write(rand.nextInt(100) + " ");
            }
            System.out.println("100 random integers written to RWdata.txt");

        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line = reader.readLine();
            if (line != null) {
                String[] numberStr = line.trim().split("\\s+");

                // create int array of same size
                int[] numbers = new int[numberStr.length];
                for (int i = 0; i < numberStr.length; i++) {
                    numbers[i] = Integer.parseInt(numberStr[i]);
                }

                Arrays.sort(numbers);

                System.out.println("Sorted integers:");
                for (int n : numbers) {
                    System.out.print(n + " ");
                }
                System.out.println();
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}

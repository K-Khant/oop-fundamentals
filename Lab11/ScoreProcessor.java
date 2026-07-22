import java.io.*;
import java.util.*;

public class ScoreProcessor {
    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter the file name containing scores: ");
        String filename = keyboard.nextLine();

        int total = 0;
        int count = 0;

        try (Scanner fileScanner = new Scanner(new File(filename))) {
            while (fileScanner.hasNextInt()) {
                int score = fileScanner.nextInt();
                total += score;
                count++;
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
            return;
        }

        double average = (double) total / count;

        System.out.println("Total score: " + total);
        System.out.printf("Average score: %.2f%n", average);
    }
}

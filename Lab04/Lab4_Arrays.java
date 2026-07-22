import java.util.Arrays;
import java.util.Scanner;

public class Lab4_Arrays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[5];

        System.out.println("Enter 5 intergers:");

        for (int i = 0; i <5; i++) {
            System.out.print("Value " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }
        Arrays.sort(numbers);

        System.out.print("Sorted Array: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();

        System.out.print("Enter a number to search for: ");
        int target = input.nextInt();

        int index = Arrays.binarySearch(numbers, target);

        System.out.println("Found " + target + " at sorted index: " + index);

        input.close();
    }
}

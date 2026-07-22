import java.util.*;

public class Task2_ArrayOutOfBounds {
    public static void main(String[] args) {

        int[] array = new int[100];
        Random rand = new Random();
        for (int i = 0; i < 100; i++) {
            array[i] = rand.nextInt();
        }

        Scanner scanner = new Scanner(System.in);

        System.out.print("Please enter index of array(0 - 99) : ");
        int index = scanner.nextInt();

        try {
            int value = array[index];
            System.out.println("The value at index is " + value + ".");
            System.out.println("End nicely.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("You refer to index that does not exist.");
        }

        System.out.println("Continuing processing ...");
    }
}

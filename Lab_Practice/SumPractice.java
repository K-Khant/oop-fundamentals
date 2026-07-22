
import java.util.InputMismatchException;
import java.util.Scanner;

public class SumPractice {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        while (true) {
            try {
                System.out.println("Enter 3 integers: ");
                int a = input.nextInt();
                int b = input.nextInt();
                int c = input.nextInt();

                System.out.println("Sum: " + (a + b + c));
                break;

            } catch (InputMismatchException e) {
                System.out.println("Enter Integer.");
                input.nextLine();
            }
        }

    }
}

import java.util.*;

public class Task1_InputMismatch {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int num1 = 0, num2 = 0;

        // keep asking until we get a valid first integer
        boolean valid = false;
        while (!valid) {
            try {
                System.out.print("Enter an integer: ");
                num1 = scanner.nextInt();
                num2 = scanner.nextInt();
                valid = true; // if both inputs are valid
            } catch (InputMismatchException e) {
                System.out.println("Try again. (Incorrect input: an integer is required)");
                scanner.nextLine(); // clear the bad input
            }
        }

        System.out.println("The number entered is " + (num1 + num2));
    }
}

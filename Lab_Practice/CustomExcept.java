
import java.util.Scanner;

public class CustomExcept {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.println("Enter triangle 3 sides: ");
            int s1 = input.nextInt();
            int s2 = input.nextInt();
            int s3 = input.nextInt();
            if (s1 + s2 <= s3 || s1 + s3 <= s2 || s2 + s3 <= s1) {
                throw new IllegalTriangleException("Invalid Triangle");

            }
            System.out.println("valid");

        } catch (IllegalTriangleException e) {
            System.out.println(e.getMessage());
        }

    }
}

class IllegalTriangleException extends Exception {

    public IllegalTriangleException(String message) {
        super(message);
    }
}

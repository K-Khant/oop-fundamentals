
import java.util.Scanner;

public class ArrayPractice {
    public static void main(String[] args) {
        int[] arr = new int[5];
        for (int i = 0; i < 5; i++) {
            arr[i] = (int)(Math.random()*100);
        }
        Scanner input = new Scanner(System.in);
        
        try {
            System.out.println("Enter index: ");
            int index = input.nextInt();
            System.out.println(arr[index]);
            
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index is out of bound.");
        }
    }
}

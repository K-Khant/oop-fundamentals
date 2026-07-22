
import java.util.Random;

public class Lab4_Math {
    public static void main(String[] args) {
        double a = 3.0;
        double b = 4.0;
        double c = Math.sqrt(Math.pow(a,2) + Math.pow(b, 2));

        System.out.println("Hypothenuse: " + c);
        
        Random random = new Random(20);

        System.out.print("Random sequence (Seed 20): ");
        for (int i = 0; i < 5; i++) {
            int num = random.nextInt(100);
            System.out.print(num + " ");
        }
        System.out.println();

        int diceRoll = random.nextInt(6) + 1;
        System.out.println("Dice Roll: "+ diceRoll);
    }
}
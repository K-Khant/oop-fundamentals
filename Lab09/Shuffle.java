import java.util.ArrayList;
import java.util.Random;

public class Shuffle {
        public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(2);
        list.add(9);
        list.add(1);

        System.out.println("Original list: " + list);
        shuffle(list);
        System.out.println("After Shuffle: " + list);
    }

        public static <E> void shuffle(ArrayList<E> list) {
        Random rand = new Random();

        for (int i = list.size() - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);

            E temp = list.get(i);
            list.set(i, list.get(j));
            list.set(j, temp);
        }
    }
}

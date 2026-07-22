
import java.util.ArrayList;

public class Min {

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(2);
        list.add(9);
        list.add(1);

        System.out.println("Original list: " + list);
        min(list);
        System.out.println("Minimum: " + min(list));
    }

    public static <E extends Comparable<E>> E min(ArrayList<E> list) {

        E min = list.get(0);

        for (int i = 1; i < list.size(); i++) {
            if (list.get(i).compareTo(min) < 0) {
                min = list.get(i);
            }
        }

        return min;
    }
}


public class GenericStack<E> {

    private E[] elements;
    private int size = 0;
    private static final int INITIAL_CAPACITY = 16;

    public GenericStack() {
        elements = (E[]) new Object[INITIAL_CAPACITY];
    }

    public void push(E value) {
        if (size >= elements.length) {
            E[] newArray = (E[]) new Object[elements.length * 2];

            for (int i = 0; i < elements.length; i++) {
                newArray[i] = elements[i];
            }

            elements = newArray;
        }

        elements[size++] = value;
    }

    public int getSize() {
        return size;
    }

    public E peek() {
        if (isEmpty()) {
            return null;
        }
        return elements[size - 1];
    }

    public E pop() {
        return elements[--size];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public String toString() {
        String result = "stack: [";
        for (int i = 0; i < size; i++) {
            result += elements[i];
            if (i < size - 1) {
                result += ", ";
            }
        }
        result += "]";
        return result;
    }
}

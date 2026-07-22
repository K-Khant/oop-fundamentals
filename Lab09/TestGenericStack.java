public class TestGenericStack {

    public static void main(String[] args) {

        GenericStack<String> stack = new GenericStack<>();

        stack.push("London");
        stack.push("Paris");
        stack.push("Berlin");

        System.out.println(stack);
        System.out.println(stack.getSize());

        System.out.println("Peek: " + stack.peek());
        System.out.println("Pop: " + stack.pop());
        System.out.println("Peek: " + stack.peek());
        
        System.out.println("After pop: " + stack);

    }
}

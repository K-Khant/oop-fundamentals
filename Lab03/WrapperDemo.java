

public class WrapperDemo {
    public static void main(String[] args) {
        
        System.out.println("Max int: " + Integer.MAX_VALUE);
        System.out.println("Min positive double: " + Double.MIN_VALUE);

        // String to Object Wrapper
        Integer intObj = Integer.valueOf("500");
        Double doubleObj = Double.valueOf("123.45");

        // Wrapper to primitive
        int intValue = doubleObj.intValue();
        System.out.println("Double to int: " + intValue);

        // String to Primitive
        int year = Integer.parseInt("1999");
        System.out.println("Parsed year: " + year);
    }
}

public class WrapperDemo {
    public static void main(String[] args) {
        System.out.println("MAx value of int: "+ Integer.MAX_VALUE);
        System.out.println("MIN value of int: "+ Integer.MIN_VALUE);

        Integer intObj = Integer.valueOf("500");
        Double doubleObj = Double.valueOf("123.45");
        String sb = String.valueOf(500);

        int intvalue = doubleObj.intValue();

        int x = Integer.parseInt("500");


    }
}

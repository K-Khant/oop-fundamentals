public class TriangleTest {
    public static void main(String[] args) {
        double s1 = 1.0;
        double s2 = 1.0;
        double s3 = 3.0;

        try {
            if (s1+s2<=s3 || s1+s3<=s2 || s2+s3<=s1) {
            throw new NoTriangleException("No Triangle");
        }
        System.out.println("Valid Triangle");

        } catch (NoTriangleException e) {
            System.out.println(e.getMessage());
        }
    }
}

class NoTriangleException extends Exception{
    public NoTriangleException(String message){
        super(message);
    }
}

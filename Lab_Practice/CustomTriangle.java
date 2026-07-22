
public class CustomTriangle {

    public static void main(String[] args) {

        try {
            Triangle t1 = new Triangle(1.0, 2.5, 2.0);
            System.out.println(t1.getPerimeter());
        } catch (InvalidTriangleException e) {
            System.out.println(e.getMessage());
            e.getSide();
        }
    }
}

class Triangle {

    double s1, s2, s3;

    public Triangle(double s1, double s2, double s3) throws InvalidTriangleException {
        if (s1 + s2 <= s3 || s1 + s3 <= s2 || s2 + s3 <= s1) {
            throw new InvalidTriangleException(s1, s2, s3);
        }
        this.s1 = s1;
        this.s2 = s2;
        this.s3 = s3;
    }

    public double getPerimeter() {
        return s1 + s2 + s3;
    }

}

class InvalidTriangleException extends Exception {

    double s1, s2, s3;

    public InvalidTriangleException(double s1, double s2, double s3) {
        super("Invalid Triangle");
        this.s1 = s1;
        this.s2 = s2;
        this.s3 = s3;
    }

    public void getSide() {
        System.out.println("Sides: " + s1 + ", " + s2 + ", " + s3);
    }

}

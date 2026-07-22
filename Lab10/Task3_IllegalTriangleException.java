class IllegalTriangleException extends Exception {

    private double side1, side2, side3;

    public IllegalTriangleException(double side1, double side2, double side3) {
        super("Illegal triangle");
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    public double getSide1() {
        return side1;
    }

    public double getSide2() {
        return side2;
    }

    public double getSide3() {
        return side3;
    }
}

class Triangle {

    private double side1, side2, side3;

    /** Construct a triangle with the specified sides */
    public Triangle(double side1, double side2, double side3)
            throws IllegalTriangleException {

        if (side1 + side2 <= side3 ||
            side1 + side3 <= side2 ||
            side2 + side3 <= side1) {

            throw new IllegalTriangleException(side1, side2, side3);
        }

        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    public double getPerimeter() {
        return side1 + side2 + side3;
    }

    public double getArea() {
        double s = getPerimeter() / 2;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }
}

public class Task3_IllegalTriangleException {

    public static void main(String[] args) {

        try {
            Triangle t1 = new Triangle(1.5, 2.5, 2.5);
            System.out.println("Perimeter for t1: " + t1.getPerimeter());
            System.out.println("Area for t1: " + t1.getArea());
        } 
        catch (IllegalTriangleException e) {
            System.out.println("Illegal triangle");
            System.out.println("Side1: " + e.getSide1());
            System.out.println("Side2: " + e.getSide2());
            System.out.println("Side3: " + e.getSide3());
        }

        try {
            Triangle t2 = new Triangle(1.0, 2.0, 3.0);
            System.out.println("Perimeter for t2: " + t2.getPerimeter());
        } 
        catch (IllegalTriangleException e) {
            System.out.println("Illegal triangle");
            System.out.println("Side1: " + e.getSide1());
            System.out.println("Side2: " + e.getSide2());
            System.out.println("Side3: " + e.getSide3());
        }
    }
}
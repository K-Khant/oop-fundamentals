abstract class Shape {

    abstract double getArea();
    abstract double getPerimeter();
}

class Rectangle extends Shape {

    double length;
    double width;

    public Rectangle(double l, double w) {
        length = l;
        width = w;
    }

    double getArea() {
        return length * width;
    }

    double getPerimeter() {
        return 2 * (length + width);
    }
}

public class TestShape {

    public static void main(String[] args) {

        Shape s = new Rectangle(5, 3);

        System.out.println("Area: " + s.getArea());
        System.out.println("Perimeter: " + s.getPerimeter());
    }
}
package Lab02;

public class MyRectangle {
    public static void main(String[] args) {

        Rectangle square = new Rectangle(5, 5);
        
        Rectangle nonSquare = new Rectangle(5, 8);
        
        System.out.println("Square 5 x 5");
        System.out.println("Area: " + square.calculateArea());
        System.out.println("Perimeter: " + square.calculatePerimeter());
        System.out.println();
        
        System.out.println("Non-Square 5 x 8");
        System.out.println("Area: " + nonSquare.calculateArea());
        System.out.println("Perimeter: " + nonSquare.calculatePerimeter());
    }
}
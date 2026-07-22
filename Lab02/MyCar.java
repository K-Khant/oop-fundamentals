package Lab02;

public class MyCar {
    public static void main(String[] args) {
        
        Car Toyota = new Car("red");
        Toyota.setSpeed(200);
        Toyota.setMileage(1345);
        
        Car Honda = new Car("blue");
        Honda.setSpeed(300);
        Honda.setMileage(8987);
        
        // Toyota
        System.out.println("Toyota's color: " + Toyota.getColor());
        System.out.println("Toyota's speed: " + Toyota.getSpeed());
        System.out.println("Toyota's mileage: " + Toyota.getMileage());

        System.out.println();
        
        // Honda
        System.out.println("Honda's color: " + Honda.getColor());
        System.out.println("Honda's speed: " + Honda.getSpeed());
        System.out.println("Honda's mileage: " + Honda.getMileage());
    }
}
package Lab02;

public class Car {
    // Attributes
    private String color;
    private int speed;
    private int mileage;
    
    // Constructor
    public Car(String col) {
        color = col;
        speed = 0;
        mileage = 0;
    }
    
    public String getColor() {
        return color;
    }
    
    public int getSpeed() {
        return speed;
    }
    
    public int getMileage() {
        return mileage;
    }
    
    public void setSpeed(int spd) {
        speed = spd;
    }
    
    public void setMileage(int ml) {
        mileage = ml;
    }
}
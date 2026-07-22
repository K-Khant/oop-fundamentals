package Lab02;

public class Dog {
    // Attributes
    String color;
    float weight;
    
    // Constructor
    public Dog(String col, float wg) {
        color = col;
        weight = wg;
    }
    
    public String getColor() {
        return color;
    }
    
    public float getWeight() {
        return weight;
    }
}
package Lab02;

public class Rectangle {
    //Attributes
    float width;
    float height;

    //Constructer
    public Rectangle(float hei, float wid) {
        height = hei;
        width = wid;
    }
    //Behaviors
    public float calculateArea() {
        return width * height;
    }
    
    public float calculatePerimeter() {
        return 2 * (width + height);
    }
}

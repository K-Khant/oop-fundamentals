
public class Vehicle {

    protected  String brand;
    protected  int speed;

    public Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    public String displayInfo(){
        return "Brand: "+ brand+ ", Speed: "+speed;
    }

}

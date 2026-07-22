public class VehicleCar extends Vehicle{
    private int door;

    public VehicleCar(String brand, int speed, int door){
        super(brand, speed);
        this.door = door;
    }

    @Override
    public String displayInfo(){
        return "Brand: "+ brand+ ", Speed: "+speed+ "Doors: "+door;
    }
}

public class VehicleMoto extends Vehicle{
    private boolean hasSidecar;

    public VehicleMoto(String brand, int speed, boolean hasSidecar){
        super(brand, speed);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public String displayInfo(){
        return "Brand: "+ brand+ ", Speed: "+speed+ ", Sidecar: "+hasSidecar;
    }
}

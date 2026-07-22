
public class VehicleTest {

    public static void main(String[] args) {
        VehicleCar car = new VehicleCar("Toyota", 180, 4);
        VehicleMoto moto = new VehicleMoto("Harley", 150, true);

        System.out.println(car.displayInfo());
        System.out.println(moto.displayInfo());
    }
}

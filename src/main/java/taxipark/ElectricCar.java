package taxipark;

public class ElectricCar extends Car {
    public ElectricCar(String brand, String model,
                       double price, int maxSpeed) {
        // паливо = 0
        super("Electric", brand, model, price, 0.0, maxSpeed);
    }
}


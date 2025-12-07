package taxipark;

public abstract class Car {
    private String type;            // Sedan, SUV, Electric
    private String brand;
    private String model;
    private double price;
    private double fuelConsumption; // л/100 км, для Electric = 0
    private int maxSpeed;

    protected Car(String type, String brand, String model,
                  double price, double fuelConsumption, int maxSpeed) {
        this.type = type;
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.fuelConsumption = fuelConsumption;
        this.maxSpeed = maxSpeed;
    }

    public String getType() {
        return type;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public double getPrice() {
        return price;
    }

    public double getFuelConsumption() {
        return fuelConsumption;
    }

    public int getMaxSpeed() {
        return maxSpeed;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setFuelConsumption(double fuelConsumption) {
        this.fuelConsumption = fuelConsumption;
    }

    public void setMaxSpeed(int maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s, price=%.2f, fuel=%.2f л/100км, maxSpeed=%d км/год",
                type, brand, model, price, fuelConsumption, maxSpeed);
    }

    /**
     * Рядок у форматі для файлу.
     */
    public String toFileLine() {
        return String.join(";",
                type,
                brand,
                model,
                String.valueOf(price),
                String.valueOf(fuelConsumption),
                String.valueOf(maxSpeed));
    }
}


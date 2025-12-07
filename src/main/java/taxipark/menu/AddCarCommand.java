package taxipark.menu;

import taxipark.*;

import java.util.Scanner;

public class AddCarCommand extends AbstractCommand {

    private final Scanner scanner;

    public AddCarCommand(TaxiPark taxiPark, Scanner scanner) {
        super(taxiPark, "Add a new car to the taxi park");
        this.scanner = scanner;
    }

    @Override
    public void execute(String[] args) {
        try {
            System.out.print("Enter type (Sedan/SUV/Electric): ");
            String type = scanner.nextLine().trim();

            System.out.print("Enter brand: ");
            String brand = scanner.nextLine().trim();

            System.out.print("Enter model: ");
            String model = scanner.nextLine().trim();

            System.out.print("Enter price: ");
            double price = Double.parseDouble(scanner.nextLine().trim());

            Car car;
            if (type.equalsIgnoreCase("Electric")) {
                System.out.print("Enter max speed: ");
                int maxSpeed = Integer.parseInt(scanner.nextLine().trim());
                car = new ElectricCar(brand, model, price, maxSpeed);
            } else {
                System.out.print("Enter fuel consumption (l/100km): ");
                double fuel = Double.parseDouble(scanner.nextLine().trim());
                System.out.print("Enter max speed: ");
                int maxSpeed = Integer.parseInt(scanner.nextLine().trim());

                if (type.equalsIgnoreCase("SUV")) {
                    car = new SUV(brand, model, price, fuel, maxSpeed);
                } else {
                    car = new Sedan(brand, model, price, fuel, maxSpeed);
                }
            }

            taxiPark.addCar(car);
            System.out.println("Car added: " + car);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format. Car not added.");
        }
    }
}


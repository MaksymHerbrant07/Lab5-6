package taxipark.menu;

import taxipark.Car;
import taxipark.TaxiPark;

import java.util.List;
import java.util.Scanner;

public class FindBySpeedRangeCommand extends AbstractCommand {

    private final Scanner scanner;

    public FindBySpeedRangeCommand(TaxiPark taxiPark, Scanner scanner) {
        super(taxiPark, "Find cars by speed range");
        this.scanner = scanner;
    }

    @Override
    public void execute(String[] args) {
        try {
            System.out.print("Enter min speed: ");
            int min = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Enter max speed: ");
            int max = Integer.parseInt(scanner.nextLine().trim());

            List<Car> result = taxiPark.findBySpeedRange(min, max);
            if (result.isEmpty()) {
                System.out.println("No cars found in this speed range.");
            } else {
                System.out.println("Cars in speed range [" + min + ", " + max + "]:");
                for (Car car : result) {
                    System.out.println(" - " + car);
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format.");
        }
    }
}

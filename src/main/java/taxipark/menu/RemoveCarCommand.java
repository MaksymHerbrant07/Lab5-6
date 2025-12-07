package taxipark.menu;

import taxipark.TaxiPark;

import java.util.Scanner;

public class RemoveCarCommand extends AbstractCommand {

    private final Scanner scanner;

    public RemoveCarCommand(TaxiPark taxiPark, Scanner scanner) {
        super(taxiPark, "Remove car by index");
        this.scanner = scanner;
    }

    @Override
    public void execute(String[] args) {
        System.out.print("Enter car number to remove: ");
        try {
            int index = Integer.parseInt(scanner.nextLine().trim()) - 1;
            boolean removed = taxiPark.removeCar(index);
            if (removed) {
                System.out.println("Car removed.");
            } else {
                System.out.println("Invalid index.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
        }
    }
}


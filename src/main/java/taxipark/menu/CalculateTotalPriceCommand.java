package taxipark.menu;

import taxipark.TaxiPark;

public class CalculateTotalPriceCommand extends AbstractCommand {

    public CalculateTotalPriceCommand(TaxiPark taxiPark) {
        super(taxiPark, "Calculate total price of all cars");
    }

    @Override
    public void execute(String[] args) {
        double total = taxiPark.getTotalPrice();
        System.out.printf("Total price of taxi park: %.2f%n", total);
    }
}


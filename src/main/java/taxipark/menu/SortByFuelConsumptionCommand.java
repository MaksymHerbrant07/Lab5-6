package taxipark.menu;

import taxipark.TaxiPark;

public class SortByFuelConsumptionCommand extends AbstractCommand {

    public SortByFuelConsumptionCommand(TaxiPark taxiPark) {
        super(taxiPark, "Sort cars by fuel consumption");
    }

    @Override
    public void execute(String[] args) {
        taxiPark.sortByFuelConsumption();
        System.out.println("Cars sorted by fuel consumption.");
    }
}

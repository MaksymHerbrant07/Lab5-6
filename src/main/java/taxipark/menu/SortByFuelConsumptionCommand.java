package taxipark.menu;

import taxipark.TaxiPark;

public class SortByFuelConsumptionCommand extends AbstractCommand {

    public SortByFuelConsumptionCommand(TaxiPark taxiPark) {
        super(taxiPark, "Sort cars by fuel consumption");
    }

    @Override
    public void execute(String[] args) {
        System.out.println("[SortByFuel] TODO: implement sorting logic");
    }
}

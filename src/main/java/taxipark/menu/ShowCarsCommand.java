package taxipark.menu;

import taxipark.TaxiPark;

public class ShowCarsCommand extends AbstractCommand {

    public ShowCarsCommand(TaxiPark taxiPark) {
        super(taxiPark, "Show all cars in the taxi park");
    }

    @Override
    public void execute(String[] args) {
        System.out.println("[ShowCars] TODO: implement showing cars");
    }
}

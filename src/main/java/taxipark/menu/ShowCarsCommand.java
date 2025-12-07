package taxipark.menu;

import taxipark.Car;
import taxipark.TaxiPark;

import java.util.List;

public class ShowCarsCommand extends AbstractCommand {

    public ShowCarsCommand(TaxiPark taxiPark) {
        super(taxiPark, "Show all cars in the taxi park");
    }

    @Override
    public void execute(String[] args) {
        List<Car> cars = taxiPark.getCars();
        if (cars.isEmpty()) {
            System.out.println("Taxi park is empty.");
            return;
        }
        for (int i = 0; i < cars.size(); i++) {
            System.out.printf("%d) %s%n", i + 1, cars.get(i));
        }
    }
}

package taxipark;

import taxipark.menu.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        TaxiPark taxiPark = new TaxiPark();
        Scanner scanner = new Scanner(System.in);

        Menu menu = new Menu(scanner);

        // базові з умови
        menu.register("load", new LoadFromFileCommand(taxiPark));
        menu.register("list", new ShowCarsCommand(taxiPark));
        menu.register("sort_fuel", new SortByFuelConsumptionCommand(taxiPark));
        menu.register("find_speed", new FindBySpeedRangeCommand(taxiPark, scanner));
        menu.register("total_price", new CalculateTotalPriceCommand(taxiPark));

        // додаткові, щоб розширити функціонал
        menu.register("add_car", new AddCarCommand(taxiPark, scanner));
        menu.register("remove_car", new RemoveCarCommand(taxiPark, scanner));

        menu.run();
    }
}

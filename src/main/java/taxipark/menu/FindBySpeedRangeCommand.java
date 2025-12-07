package taxipark.menu;

import taxipark.TaxiPark;
import java.util.Scanner;

public class FindBySpeedRangeCommand extends AbstractCommand {

    private final Scanner scanner;

    public FindBySpeedRangeCommand(TaxiPark taxiPark, Scanner scanner) {
        super(taxiPark, "Find cars by speed range");
        this.scanner = scanner;
    }

    @Override
    public void execute(String[] args) {
        System.out.println("[FindBySpeedRange] TODO: implement speed search");
    }
}

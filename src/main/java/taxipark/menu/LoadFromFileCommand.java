package taxipark.menu;

import taxipark.TaxiPark;

public class LoadFromFileCommand extends AbstractCommand {

    private static final String DEFAULT_FILE = "cars.txt";

    public LoadFromFileCommand(TaxiPark taxiPark) {
        super(taxiPark, "Load taxi park data from file (and create it if missing)");
    }

    @Override
    public void execute(String[] args) {
        String fileName = DEFAULT_FILE;
        if (args.length > 0) {
            fileName = args[0];
        }

        try {
            taxiPark.loadFromFile(fileName);
            System.out.println("Cars loaded from file: " + fileName);
        } catch (Exception e) {
            System.out.println("Error while loading from file: " + e.getMessage());
        }
    }
}

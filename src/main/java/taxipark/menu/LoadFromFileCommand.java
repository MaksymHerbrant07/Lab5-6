package taxipark.menu;

import taxipark.TaxiPark;

public class LoadFromFileCommand extends AbstractCommand {

    public LoadFromFileCommand(TaxiPark taxiPark) {
        super(taxiPark, "Load taxi park data from file");
    }

    @Override
    public void execute(String[] args) {
        System.out.println("[LoadFromFile] TODO: implement loading logic");
    }
}

package taxipark.menu;

import taxipark.TaxiPark;

public abstract class AbstractCommand implements Command {

    protected final TaxiPark taxiPark;
    private final String description;

    public AbstractCommand(TaxiPark taxiPark, String description) {
        this.taxiPark = taxiPark;
        this.description = description;
    }

    @Override
    public String getDescription() {
        return description;
    }
}

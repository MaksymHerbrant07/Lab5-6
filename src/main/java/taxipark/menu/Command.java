package taxipark.menu;

public interface Command {
    String getDescription();
    void execute(String[] args);
}

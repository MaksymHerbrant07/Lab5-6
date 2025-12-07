package taxipark.menu;

import java.util.*;

public class Menu implements Command {

    private final Map<String, Command> commands = new LinkedHashMap<>();
    private final Scanner scanner;
    private boolean running = true;

    public Menu(Scanner scanner) {
        this.scanner = scanner;
    }

    public void register(String key, Command command) {
        commands.put(key.toLowerCase(), command);
    }

    @Override
    public String getDescription() {
        return "Main menu";
    }

    @Override
    public void execute(String[] args) {
        run();
    }

    public void run() {
        System.out.println("=== Taxi Park Console Menu ===");
        System.out.println("Type 'help' to list commands, 'exit' to quit.");

        while (running) {
            System.out.print("> ");

            if (!scanner.hasNextLine()) break;
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) continue;

            String[] parts = input.split("\\s+");
            String key = parts[0].toLowerCase();

            if (key.equals("help")) {
                printHelp();
                continue;
            }

            if (key.equals("exit")) {
                running = false;
                System.out.println("Goodbye!");
                continue;
            }

            Command command = commands.get(key);
            if (command == null) {
                System.out.println("Unknown command: " + key);
                System.out.println("Type 'help' to see available commands.");
                continue;
            }

            String[] argsCmd = Arrays.copyOfRange(parts, 1, parts.length);
            command.execute(argsCmd);
        }
    }

    private void printHelp() {
        System.out.println("Available commands:");
        for (Map.Entry<String, Command> entry : commands.entrySet()) {
            System.out.printf("  %-15s - %s%n",
                    entry.getKey(), entry.getValue().getDescription());
        }
        System.out.println("  help            - show this help");
        System.out.println("  exit            - exit the application");
    }
}

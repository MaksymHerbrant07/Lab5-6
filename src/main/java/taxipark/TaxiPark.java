package taxipark;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

public class TaxiPark {

    private final List<Car> cars = new ArrayList<>();

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }

    public void addCar(Car car) {
        cars.add(car);
    }

    public boolean removeCar(int index) {
        if (index < 0 || index >= cars.size()) {
            return false;
        }
        cars.remove(index);
        return true;
    }

    public void clear() {
        cars.clear();
    }

    public double getTotalPrice() {
        double sum = 0.0;
        for (Car car : cars) {
            sum += car.getPrice();
        }
        return sum;
    }

    public void sortByFuelConsumption() {
        cars.sort(Comparator.comparingDouble(Car::getFuelConsumption));
    }

    public List<Car> findBySpeedRange(int minSpeed, int maxSpeed) {
        return cars.stream()
                .filter(c -> c.getMaxSpeed() >= minSpeed && c.getMaxSpeed() <= maxSpeed)
                .collect(Collectors.toList());
    }

    // ======= робота з файлом =======

    public void loadFromFile(String fileName) throws IOException {
        Path path = Paths.get(fileName);

        // якщо файлу нема — створюємо з дефолтними даними
        if (Files.notExists(path)) {
            createDefaultFile(path);
        }

        cars.clear();

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            while ((line = reader.readLine()) != null) {
                Car car = parseCar(line);
                if (car != null) {
                    cars.add(car);
                }
            }
        }
    }

    public void saveToFile(String fileName) throws IOException {
        Path path = Paths.get(fileName);
        try (BufferedWriter writer = Files.newBufferedWriter(path)) {
            for (Car car : cars) {
                writer.write(car.toFileLine());
                writer.newLine();
            }
        }
    }

    private void createDefaultFile(Path path) throws IOException {
        List<String> defaultLines = List.of(
                "Sedan;Toyota;Camry;30000;7.5;210",
                "SUV;BMW;X5;55000;9.8;240",
                "Electric;Tesla;Model 3;48000;0;225"
        );
        Files.write(path, defaultLines);
    }

    private Car parseCar(String line) {
        if (line == null || line.isBlank()) return null;

        String[] parts = line.split(";");
        if (parts.length != 6) return null;

        String type = parts[0].trim();
        String brand = parts[1].trim();
        String model = parts[2].trim();
        double price = Double.parseDouble(parts[3].trim());
        double fuel = Double.parseDouble(parts[4].trim());
        int maxSpeed = Integer.parseInt(parts[5].trim());

        switch (type) {
            case "Sedan":
                return new Sedan(brand, model, price, fuel, maxSpeed);
            case "SUV":
                return new SUV(brand, model, price, fuel, maxSpeed);
            case "Electric":
                // для електро паливо в файлі може бути 0, але maxSpeed беремо як є
                return new ElectricCar(brand, model, price, maxSpeed);
            default:
                // якщо тип невідомий — підстрахуємось як Sedan
                return new Sedan(brand, model, price, fuel, maxSpeed);
        }
    }
}

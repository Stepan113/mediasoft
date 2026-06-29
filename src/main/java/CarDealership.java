import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CarDealership {
    private List<Car> cars = new ArrayList<>();

    public boolean addCar(final Car car) {
        if (car == null) {
            System.out.println("Машина не может быть null");
            return false;
        }
        if (cars.stream()
                .map(Car::getVIN)
                .anyMatch(vin -> car.getVIN().equals(vin))) {
            return false;
        }
        cars.add(car);
        return true;
    }

    public List<Car> findAllByManufacturer(final String manufacturer) {
        if (manufacturer == null) return List.of();
        List<Car> carsManufacturer = cars.stream()
                .filter(car -> manufacturer.equals(car.getManufacturer()))
                .toList();
        if (carsManufacturer.isEmpty()) {
            System.out.println("Ничего не нашли");
        }
        return carsManufacturer;
    }

    public double getAvgPriceByType(final TypeCar type) {
        return cars.stream()
                .filter(car -> car.getType() == type)
                .mapToDouble(Car::getPrice)
                .average()
                .orElse(0.0);
    }

    public List<Car> getCarsSortedByYearRelease() {
        return cars.stream()
                .sorted().toList();
    }

    public Map<String, Object> getStatistic() {
        Map<String, Object> statistic = new HashMap<>();
        Map<TypeCar, Long> countCarByType = cars.stream()
                .collect(Collectors.groupingBy(Car::getType, Collectors.counting()));

        statistic.put("Количество машин каждого типа", countCarByType);
        statistic.put("Самая старая машина", cars.stream().min(Comparator.comparing(Car::getYearRelease)).orElse(null));
        statistic.put("Самая новая машина", cars.stream().max(Comparator.comparing(Car::getYearRelease)).orElse(null));

        return statistic;
    }

}

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

public class Task2 {
    public static void main(String[] args) {
        // Задание 1
        int[] releaseYears = new Random().ints(50, 2000, 2025).toArray();
        Arrays.stream(releaseYears).filter(i -> i > 2015).forEach(i -> System.out.println(i + " "));
        double avg = Arrays.stream(releaseYears).map(i -> 2026 - i).average().orElse(0.0);
        System.out.println("Средний возраст - " + avg);
        System.out.println();

        // Задание 2
        List<String> titleCar = List.of("Toyota Camry", "BMW X5", "Вишневая семерка",
                "Lamborghini Urus", "Porsche 911",
                "Вишневая семерка", "Lamborghini Urus", "Tesla");
        Set<String> titleCarSet = titleCar.stream()
                .map(title -> "tesla".equalsIgnoreCase(title) ? "ELECTRO_CAR" : title)
                .distinct().sorted(Comparator.reverseOrder())
                .peek(System.out::println)
                .collect(Collectors.toSet());
        System.out.println();

        // Задание 3
        Set<Car> carHashSet = new HashSet<>();
        carHashSet.add(new Car("13246543", "model1", "manufacturer1", 2026, 654654, 645.654));
        carHashSet.add(new Car("9884652", "model2", "manufacturer2", 2025, 94865, 965.21));
        carHashSet.add(new Car("65645", "model4", "manufacturer4", 2024, 57465, 64.54));
        carHashSet.forEach(System.out::println);
        System.out.println();

        // Задание 4
        List<Car> cars = List.of(
                new Car("13246543", "model1", "manufacturer1", 2026, 654654, 645.654),
                new Car("9884652", "model2", "manufacturer2", 2025, 39865, 965.21),
                new Car("65645", "model4", "manufacturer3", 2024, 49465, 64.54)
        );
        cars.stream()
                .filter(car -> car.getMileage() < 50000)
                .sorted(Comparator.comparing(Car::getPrice).reversed())
                .limit(3)
                .forEach(System.out::println);
        double avgMileage = cars.stream().mapToInt(Car::getMileage).average().orElse(0.0);
        Map<String, List<Car>> groups = cars.stream().collect(Collectors.groupingBy(Car::getManufacturer));

    }
}

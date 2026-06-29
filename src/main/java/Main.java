import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final CarDealership dealership = new CarDealership();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;
        while (!exit) {
            printMenu();
            int choice = readInt("Выберите пункт: ");
            switch (choice) {
                case 1 -> addCar();
                case 2 -> findByManufacturer();
                case 3 -> avgPriceByType();
                case 4 -> showSortedByYear();
                case 5 -> showStatistics();
                case 6 -> exit = true;
                default -> System.out.println("Неверный ввод, попробуйте снова.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n=== МЕНЮ АВТОЦЕНТРА ===");
        System.out.println("1. Добавить машину");
        System.out.println("2. Найти все машины производителя");
        System.out.println("3. Средняя цена по типу");
        System.out.println("4. Показать все машины (от новых к старым)");
        System.out.println("5. Показать статистику");
        System.out.println("6. Выход");
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Ошибка! Введите число: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private static double readDouble(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.print("Ошибка! Введите число: ");
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }

    private static void addCar() {
        System.out.println("\n--- Добавление машины ---");
        String vin = readString("VIN: ");
        String model = readString("Модель: ");
        String manufacturer = readString("Производитель: ");
        int year = readInt("Год выпуска: ");
        int mileage = readInt("Пробег (км): ");
        double price = readDouble("Цена: ");
        System.out.println("Доступные типы: " + Arrays.toString(TypeCar.values()));
        String typeStr = readString("Тип (введите название из списка): ");
        TypeCar type;
        try {
            type = TypeCar.valueOf(typeStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            System.out.println("Неизвестный тип, будет установлен NONE");
            type = TypeCar.NONE;
        }

        Car car = new Car(vin, model, manufacturer, year, mileage, price);
        car.setType(type);

        if (dealership.addCar(car)) {
            System.out.println("Машина успешно добавлена!");
        } else {
            System.out.println("Дубликат VIN!");
        }
    }

    private static void findByManufacturer() {
        String manufacturer = readString("Введите производителя: ");
        List<Car> found = dealership.findAllByManufacturer(manufacturer);
        if (found.isEmpty()) {
            System.out.println("Машин этого производителя нет.");
        } else {
            System.out.println("Найденные машины:");
            found.forEach(System.out::println);
        }
    }

    private static void avgPriceByType() {
        System.out.println("Доступные типы: " + Arrays.toString(TypeCar.values()));
        String typeStr = readString("Введите тип: ");
        TypeCar type;
        try {
            type = TypeCar.valueOf(typeStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            System.out.println("Неизвестный тип, будет использован NONE");
            type = TypeCar.NONE;
        }
        dealership.getAvgPriceByType(type);
    }

    private static void showSortedByYear() {
        List<Car> sorted = dealership.getCarsSortedByYearRelease();
        if (sorted.isEmpty()) {
            System.out.println("Список машин пуст.");
        } else {
            System.out.println("Машины, отсортированные по году выпуска (от новых к старым):");
            sorted.forEach(System.out::println);
        }
    }

    private static void showStatistics() {
        Map<String, Object> stats = dealership.getStatistic();
        System.out.println("\n=== СТАТИСТИКА ===");
        System.out.println("Количество машин по типам:");
        Map<TypeCar, Long> countByType = (Map<TypeCar, Long>) stats.get("Количество машин каждого типа");
        countByType.forEach((type, count) -> System.out.println("  " + type + ": " + count));

        Car oldest = (Car) stats.get("Самая старая машина");
        Car newest = (Car) stats.get("Самая новая машина");
        System.out.println("Самая старая: " + (oldest != null ? oldest : "нет машин"));
        System.out.println("Самая новая: " + (newest != null ? newest : "нет машин"));
    }
}
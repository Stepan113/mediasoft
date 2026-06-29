import java.util.Objects;

public class Car implements Comparable<Car> {

    private String VIN;
    private String model;
    private String manufacturer;
    private int yearRelease;
    private int mileage;
    private double price;
    private TypeCar type = TypeCar.NONE;

    public Car(
            final String VIN,
            final String model,
            final String manufacturer,
            final int yearRelease,
            final int mileage,
            final double price) {
        this.VIN = VIN;
        this.model = model;
        this.manufacturer = manufacturer;
        this.yearRelease = yearRelease;
        this.mileage = mileage;
        this.price = price;
    }

    public String getVIN() {
        return VIN;
    }

    public String getModel() {
        return model;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public int getYearRelease() {
        return yearRelease;
    }

    public int getMileage() {
        return mileage;
    }

    public double getPrice() {
        return price;
    }

    public TypeCar getType() {
        return type;
    }

    public void setType(TypeCar type) {
        this.type = type;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return Objects.equals(VIN, car.VIN);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(VIN);
    }

    @Override
    public int compareTo(Car car) {
        return Integer.compare(car.yearRelease, this.yearRelease);
    }

    @Override
    public String toString() {
        return "Car{" +
                "VIN='" + VIN + '\'' +
                ", model='" + model + '\'' +
                ", manufacturer='" + manufacturer + '\'' +
                ", yearRelease=" + yearRelease +
                ", mileage=" + mileage +
                ", price=" + price +
                '}';
    }
}

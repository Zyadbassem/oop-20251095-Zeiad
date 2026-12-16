import java.util.Objects;

class Vehicle {
    protected String brand;

    public Vehicle(String brand) {
        this.brand = brand;
    }

    protected String getSpecs() {
        return "Vehicle Brand: " + brand;
    }
}

class Car extends Vehicle {
    private int numDoors;

    public Car(String brand, int numDoors) {
        super(brand);
        this.numDoors = numDoors;
    }

    public int getNumDoors() {
        return numDoors;
    }

    @Override
    public String getSpecs() {
        return "Car Brand: " + brand + " | Doors: " + numDoors;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Car)) return false;
        Car car = (Car) o;
        return numDoors == car.numDoors && Objects.equals(brand, car.brand);
    }
}

class Bicycle extends Vehicle {
    private boolean hasBasket;

    public Bicycle(String brand, boolean hasBasket) {
        super(brand);
        this.hasBasket = hasBasket;
    }

    public boolean isHasBasket() {
        return hasBasket;
    }

    @Override
    public String getSpecs() {
        return "Bicycle Brand: " + brand + " | Has Basket: " + hasBasket;
    }
}

public class Problem1 {
    public static void inspectVehicle(Vehicle v) {
        System.out.println(v.getSpecs());
        if (v instanceof Car) {
            Car c = (Car) v;
            System.out.println(" -> [Car Specific Call] Number of Doors: " + c.getNumDoors());
        } else if (v instanceof Bicycle) {
            Bicycle b = (Bicycle) v;
            System.out.println(" -> [Bicycle Specific Call] Has Basket: " + b.isHasBasket());
        } else {
            System.out.println(" -> Unknown vehicle type.");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Vehicle v1 = new Car("Toyota", 4);
        Vehicle v2 = new Bicycle("Trek", true);
        Vehicle v3 = new Vehicle("Generic");

        inspectVehicle(v1);
        inspectVehicle(v2);
        inspectVehicle(v3);

        Car car1 = new Car("Honda", 4);
        Car car2 = new Car("Honda", 4);

        System.out.println("car1 == car2      : " + (car1 == car2));
        System.out.println("car1.equals(car2) : " + car1.equals(car2));
    }
}

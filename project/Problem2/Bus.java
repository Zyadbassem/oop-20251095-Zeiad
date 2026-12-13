public class Bus extends Vehicle {
    int capacity;

    public Bus(int capacity, String id, String model, double basePrice) {
        super(id, model, basePrice);
        this.capacity = capacity;
    }

    @Override
    public double calculatePrice(int days) {
        return getBasePrice() * days * 1.2;
    }

}

public class Car extends Vehicle {
    int seats;

    public Car(int seats, String id, String model, double basePrice) {
        super(id, model, basePrice);
        this.seats = seats;
    }

    @Override
    public double calculatePrice(int days) {
        return getBasePrice() * days;
    }


}

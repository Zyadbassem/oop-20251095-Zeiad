public class Bike extends Vehicle{

    public Bike(String id, String model, double basePrice) {
        super(id, model, basePrice);
    }

    @Override
    public double calculatePrice(int days) {
        return getBasePrice() * days * 0.8;
    }

}

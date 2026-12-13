public abstract class Vehicle implements Rentable {
    protected final String id;
    protected final String model;
    protected final double basePrice;
    protected boolean rented;
    protected Customer rentedBy;

    public Vehicle(String id, String model, double basePrice) {
        this.id = id;
        this.model = model;
        this.basePrice = basePrice;
        this.rented = false;
    }

    public String getId() {
        return id;
    }

    public String getModel() {
        return model;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public boolean isRented() {
        return rented;
    }

    public Customer getRentedBy() {
        return rentedBy;
    }

    public void setRented(boolean rented) {
        this.rented = rented;
    }

    public abstract double calculatePrice(int days);

    public boolean rent(int days, Customer c){
        if (rented) {
            return false;
        }
        rented = true;
        rentedBy = c;
        return true;
    }

    public void returnVehicle(){
        rented = false;
        rentedBy = null;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Model: " + model + " | Price/Day: " + basePrice + " | Rented: " + rented;
    }


}
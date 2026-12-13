public interface Rentable {
    boolean rent(int days, Customer c);
    void returnVehicle();
}
package com.mycompany.mavenproject57;
public class RentalManage {
    static Vehicle[] vehicle = new Vehicle[100];
    static Customer[] customer = new Customer[100];

    static int vCount = 0;
    static int cCount = 0;
    static int totalRentals = 0;

    public static boolean addV(Vehicle v){
        if(vCount == 100){
            System.out.println("Vehicle List is full");
            return false;
        }
        if(searchVehicle(v.getId()) != null){
            System.out.println("Vehicle ID Already Exists! ");
        }
        vehicle[vCount] = v;
        vCount++;

        return true;
    }
    public static boolean addCustomer(Customer c) {

        if (cCount == 100) {
            System.out.println("Customer list is full!");
            return false;
        }

        if (searchCustomer(c.getID()) != null) {
            System.out.println("Duplicate Customer ID!");
            return false;
        }

        customer[cCount] = c;
        cCount++;

        return true;
    }
    public static Vehicle searchVehicle(String id){
        for(int i = 0 ; i<vCount ; i++){
            if(vehicle[i].getId().equals(id)){
                return vehicle[i];
            }
        }
        return null;
    }
    public static Customer searchCustomer(String id){
        for(int i = 0 ; i<cCount ; i++){
            if(customer[i].getID().equals(id)){
                return customer[i];
            }
        }
        return null;
    }
    public static void listVehicles() {

        System.out.println("---Vehicle List---");
        for (int i = 0; i < vCount; i++) {
            System.out.println(vehicle[i]);
        }
    }
    public static void listCustomers() {

        System.out.println("--- Customer List ---");
        for (int i = 0; i < cCount; i++) {
            System.out.println(customer[i]);
        }
    }
    public static void rentVehicle(String vehicleID,String customerID, int days) {
        Vehicle v = searchVehicle(vehicleID);
        if (v == null) {
            System.out.println("Vehicle Not found");
            return;
        }
        if (v.isRented()) {
            System.out.println("Error: Vehicle " + vehicleID + " is already rented by customer "+ v.getRentedBy().getID() );
            return;
        }
        Customer c = searchCustomer(customerID);
        if (c == null) {
            System.out.println("Customer Not found ");
            return;
        }
        if (days <= 0) {
            System.out.println("Invalid Number of days ");
            return;
        }
        v.rent(days, c);
        totalRentals++;
        System.out.println("Vehicle " + vehicleID + " rented successfully to " + c.getName());
        System.out.println("Total Price = " + v.calculatePrice(days));
    }
    public static void returnVehicle(String vehicleID) {

        Vehicle v = searchVehicle(vehicleID);
        if (v == null) {
            System.out.println("Vehicle not found!");
            return;
        }
        if (!v.isRented()) {
            System.out.println("Vehicle is not rented!");
            return;
        }
        v.returnVehicle();
        System.out.println("Vehicle " + vehicleID + " returned successfully");
    }

}
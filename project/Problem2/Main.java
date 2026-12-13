import java.util.Scanner;
public class VehicleRental {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        do{
            System.out.println("========== Vehicle Rental System ==========");
            System.out.println("1. Add new Car\n" +
                    "2. Add new Bike\n" +
                    "3. Add new Bus\n" +
                    "4. Add new Customer\n" +
                    "5. List all vehicles\n" +
                    "6. List all customers\n" +
                    "7. Rent a vehicle\n" +
                    "8. Return a vehicle\n" +
                    "0. Exit");
            System.out.print("Choose an option: ");
            choice = input.nextInt();
            input.nextLine();
            switch(choice){
                case 1 :
                    System.out.println("Enter Car ID: ");
                    String carID = input.nextLine();
                    System.out.println("Enter Model: ");
                    String carModel = input.nextLine();
                    System.out.println("Enter Base Price per Day: ");
                    double carPrice = input.nextDouble();
                    System.out.println("Enter Number of Seats: ");
                    int seats = input.nextInt();
                    input.nextLine();
                    if (carPrice <= 0 || seats <= 0) {
                        System.out.println("Invalid");
                    } else {
                        Car car = new Car(seats, carID,carModel, carPrice);

                        if (RentalManage.addV(car)) {
                            System.out.println("Car added successfully!");
                        }
                    }
                    break;
                case 2 :
                    System.out.println("Enter Bike ID: ");
                    String bikeID = input.nextLine();
                    System.out.println("Enter Model: ");
                    String bikeModel = input.nextLine();
                    System.out.println("Enter Base Price per Day: ");
                    double bikePrice = input.nextDouble();
                    input.nextLine();
                    if (bikePrice <= 0) {
                        System.out.println("Invalid !");
                    } else {
                        Bike bike = new Bike(bikeID,bikeModel, bikePrice);
                        if (RentalManage.addV(bike)) {
                            System.out.println("Bike added successfully!");
                        }
                    }
                    break;

                case 3 :
                    System.out.println("Enter Bus ID: ");
                    String busID = input.nextLine();
                    System.out.println("Enter Model: ");
                    String busModel = input.nextLine();
                    System.out.println("Enter Base Price per Day : ");
                    double busPrice = input.nextDouble();
                    System.out.println("Enter Capacity: ");
                    int capacity = input.nextInt();
                    input.nextLine();
                    if (busPrice <= 0 || capacity <= 0) {
                        System.out.println("Invalid");
                    } else {
                        Bus bus = new Bus(capacity, busID,busModel, busPrice);
                        if (RentalManage.addV(bus)) {
                            System.out.println("Bus added successfully!");
                        }
                    }
                    break;
                case 4 :
                    System.out.println("Enter Customer ID: ");
                    String customerID = input.nextLine();
                    System.out.println("Enter Customer Name : ");
                    String name = input.nextLine();
                    System.out.println("Enter Customer Phone : ");
                    String phone = input.nextLine();
                    Customer c = new Customer(customerID,name, phone);
                    if (RentalManage.addCustomer(c)) {
                        System.out.println("Customer added successfully!");
                    }
                    break;
                case 5:
                    RentalManage.listVehicles();
                    break;

                case 6:
                    RentalManage.listCustomers();
                    break;

                case 7:
                    System.out.println("Enter Vehicle ID to rent: ");
                    String rentID = input.nextLine();
                    Vehicle v = RentalManage.searchVehicle(rentID);
                    if(v==null){
                        System.out.println("Not Found");
                        break;
                    }
                    if(v.isRented()){
                        System.out.println("ERROR! VEHICLE " + rentID + " is already Rented bY Customer " + v.getRentedBy().getID() );
                        break;
                    }
                    System.out.println("Enter Customer ID: ");
                    String rentCustomerID = input.nextLine();
                    System.out.println("Enter number of days: ");
                    int days = input.nextInt();
                    input.nextLine();
                    RentalManage.rentVehicle(rentID, rentCustomerID, days);
                    break;

                case 8:
                    System.out.println("Enter Vehicle ID to return: ");
                    String returnID = input.nextLine();
                    RentalManage.returnVehicle(returnID);
                    break;

                case 0:
                    System.out.println("Exiting system... Goodbye! ");
                    break;

                default:
                    System.out.println("Invalid");
            }

        }
        while(choice != 0);
    }
}
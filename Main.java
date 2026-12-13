import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args){


 Scanner input = new Scanner(System.in);
 List<Vehicle> rentedVehicles = new ArrayList<>();
  int choice;

                do {

                    System.out.println("\nVehicle Rental System");
                    System.out.println("1. Rent a Car");
                    System.out.println("2. Rent a Bike");
                    System.out.println("3. Rent a Truck");
                    System.out.println("4. View Rented Vehicles");
                    System.out.println("5. Exit");

                    System.out.print("\nEnter your choice: ");
                    choice = input.nextInt();
                    input.nextLine();

                    switch (choice) {

                        case 1:

                            System.out.print("Enter Car Model: ");
                            String model = input.nextLine();

                            System.out.print("Enter Rental Days: ");
                            int days = input.nextInt();
                            input.nextLine();

                            Cars car = new Cars(model, days);
                            rentedVehicles.add(car);

                            car.displayDetails();
                            break;

                        case 2:

                            System.out.print("Enter Bike Brand: ");
                            String brand = input.nextLine();

                            System.out.print("Enter Rental Hours: ");
                            int hour = input.nextInt();
                            input.nextLine();

                            Bikes bike = new Bikes(brand, hour);
                            rentedVehicles.add(bike);

                            bike.displayDetails();
                            break;

                        case 3:

                            System.out.print("Enter Truck Type: ");
                            String type = input.nextLine();

                            System.out.print("Enter Rental Weeks: ");
                            int week = input.nextInt();
                            input.nextLine();

                            Trucks truck = new Trucks(type, week);
                            rentedVehicles.add(truck);

                            truck.displayDetails();
                            break;

                        case 4:

                            System.out.println("\nRented Vehicles:");

                            if (rentedVehicles.isEmpty()) {
                                System.out.println("No vehicles rented yet.");
                            } else {

                                for (Vehicle vehicle : rentedVehicles) {
                                    vehicle.displayDetails();
                                }
                            }
                            break;

                        case 5:

                            System.out.println("\nThank you for using the Vehicle Rental System!");
                            break;

                        default:

                            System.out.println("Invalid choice!");
                    }

                } while (choice != 5);

            }
        }


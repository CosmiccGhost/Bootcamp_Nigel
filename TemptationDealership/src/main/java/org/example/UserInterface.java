package org.example;
import java.math.BigDecimal;
import java.util.Scanner;
import java.util.List;
public class UserInterface {

    private Dealership dealership;

    public void display() {

        init();

        Scanner scanner = new Scanner(System.in);

        while(true){


            System.out.println("\n===== CAR DEALERSHIP =====");
            System.out.println("1) Find vehicles by price");
            System.out.println("2) Find vehicles by make/model");
            System.out.println("3) Find vehicles by year");
            System.out.println("4) Find vehicles by color");
            System.out.println("5) Find vehicles by mileage");
            System.out.println("6) Find vehicles by type");
            System.out.println("7) List all vehicles");
            System.out.println("8) Add a vehicle");
            System.out.println("9) Remove a vehicle");
            System.out.println("99) Quit");

            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine();
switch (choice){
    case "1":
        processGetByPriceRequest(scanner);
        break;


    case "2":
        System.out.println("Finding vehicles by make/model");

        break;


    case "3":
        System.out.println("Finding vehicles by year");

        break;


    case "4":
        System.out.println("Finding vehicles by color ");

        break;


    case "5":
        System.out.println("Finding vehicles by mileage");


        break;


    case "6":
        System.out.println("Finding vehicles by type");


        break;


    case "7":
        processGetAllVehiclesRequest();
        break;


    case "8":
        System.out.println("Add a vehicle");

        break;


    case "9":
        System.out.println("remove a vehicle");

        break;

    case "99":
        System.out.println("Goodbye!");
        return;


default:
    System.out.println("Invalid choice");

    break;
            }


        }
    }

    private void init() {

        DealershipFileManager fileManager = new DealershipFileManager();

        dealership = fileManager.getDealership();

    }
    private void displayVehicles(List<Vehicle> vehicles) {

        for (Vehicle vehicle : vehicles) {

            System.out.println(
                    vehicle.getYear() + " " +
                            vehicle.getMake() + " " +
                            vehicle.getModel() + " | " +
                            vehicle.getColor() + " | $" +
                            vehicle.getPrice()
            );
        }
    }

    private void processGetAllVehiclesRequest() {

        List<Vehicle> vehicles = dealership.getAllVehicles();

        displayVehicles(vehicles);
    }
    private void processGetByPriceRequest(Scanner scanner) {

        System.out.print("Enter minimum price: ");
        BigDecimal min = new BigDecimal(scanner.nextLine());

        System.out.print("Enter maximum price: ");
        BigDecimal max = new BigDecimal(scanner.nextLine());

        List<Vehicle> vehicles = dealership.getVehiclesByPrice(min, max);

        displayVehicles(vehicles);
    }
}

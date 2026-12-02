package org.example;
import Phase2Items.Contract;
import Phase2Items.ContractDataManager;
import Phase2Items.LeaseContract;
import Phase2Items.SalesContract;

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
            System.out.println("10) Sell/Lease a Vehicle");
            System.out.println("99) Quit");

            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine();
switch (choice){
    case "1":
        processGetByPriceRequest(scanner);
        break;


    case "2":
        processGetByMakeModelRequest(scanner);
        break;

    case "3":
        processGetByYearRequest(scanner);
        break;


    case "4":
        processGetByColorRequest(scanner);
        break;


    case "5":
        processGetByMileageRequest(scanner);
        break;


    case "6":
        processGetByTypeRequest(scanner);
        break;


    case "7":
        processGetAllVehiclesRequest();
        break;


    case "8":
        processAddVehicleRequest(scanner);
        break;

    case "9":
        processRemoveVehicleRequest(scanner);
        break;

    case "10":
        processSellLeaseVehicleRequest(scanner);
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
    private void processGetByMakeModelRequest(Scanner scanner) {

        System.out.print("Enter vehicle make: ");
        String make = scanner.nextLine().trim();

        System.out.print("Enter vehicle model: ");
        String model = scanner.nextLine().trim();

        List<Vehicle> vehicles = dealership.getVehiclesByMakeModel(make, model);

        displayVehicles(vehicles);
    }
    private void processGetByYearRequest(Scanner scanner) {

        System.out.print("Enter minimum year: ");
        int min = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter maximum year: ");
        int max = Integer.parseInt(scanner.nextLine());

        List<Vehicle> vehicles = dealership.getVehiclesByYear(min, max);

        displayVehicles(vehicles);
    }

    private void processGetByColorRequest(Scanner scanner) {

        System.out.print("Enter vehicle color: ");
        String color = scanner.nextLine().trim();

        List<Vehicle> vehicles = dealership.getVehiclesByColor(color);

        displayVehicles(vehicles);
    }
    private void processGetByMileageRequest(Scanner scanner) {

        System.out.print("Enter minimum mileage: ");
        int min = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter maximum mileage: ");
        int max = Integer.parseInt(scanner.nextLine());

        List<Vehicle> vehicles = dealership.getVehiclesByMileage(min, max);

        displayVehicles(vehicles);
    }

    private void processGetByTypeRequest(Scanner scanner) {

        System.out.print("Enter vehicle type (car, truck, SUV, van): ");
        String vehicleType = scanner.nextLine().trim();

        List<Vehicle> vehicles = dealership.getVehiclesByType(vehicleType);

        displayVehicles(vehicles);
    }
    private void processAddVehicleRequest(Scanner scanner) {

        System.out.print("Enter VIN: ");
        int vin = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter year: ");
        int year = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter make: ");
        String make = scanner.nextLine().trim();

        System.out.print("Enter model: ");
        String model = scanner.nextLine().trim();

        System.out.print("Enter body style (car, truck, SUV, van): ");
        String bodyStyle = scanner.nextLine().trim();

        System.out.print("Enter color: ");
        String color = scanner.nextLine().trim();

        System.out.print("Enter mileage: ");
        int odometer = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter price: ");
        BigDecimal price = new BigDecimal(scanner.nextLine());

        Vehicle vehicle = new Vehicle(
                vin, year, make, model, bodyStyle, color, odometer, price
        );
        dealership.addVehicle(vehicle);

        DealershipFileManager fileManager = new DealershipFileManager();

        fileManager.saveDealership(dealership);

        System.out.println("Vehicle added to inventory!");
    }
    private void processRemoveVehicleRequest(Scanner scanner) {

        System.out.print("Enter VIN of vehicle to remove: ");
        int vin = Integer.parseInt(scanner.nextLine());

        Vehicle vehicleToRemove = null;

        for (Vehicle vehicle : dealership.getAllVehicles()) {

            if (vehicle.getVin() == vin) {
                vehicleToRemove = vehicle;
                break;
            }
        }

        if (vehicleToRemove != null) {

            dealership.removeVehicle(vehicleToRemove);

            DealershipFileManager fileManager = new DealershipFileManager();

            fileManager.saveDealership(dealership);

            System.out.println("Vehicle removed from inventory!");

        }
        else {
            System.out.println("Vehicle not found.");
        }


    }


    private void processSellLeaseVehicleRequest(Scanner scanner) {

        System.out.print("Enter vehicle VIN: ");
        int vin = Integer.parseInt(scanner.nextLine());

        Vehicle selectedVehicle = null;

        for (Vehicle vehicle : dealership.getAllVehicles()) {

            if (vehicle.getVin() == vin) {
                selectedVehicle = vehicle;
                break;
            }
        }

        if (selectedVehicle == null) {
            System.out.println("Vehicle not found.");
            return;
        }

        System.out.print("Enter customer name: ");
        String customerName = scanner.nextLine().trim();

        System.out.print("Enter customer email: ");
        String customerEmail = scanner.nextLine().trim();

        System.out.println("Vehicle selected: " +
                selectedVehicle.getYear() + " " +
                selectedVehicle.getMake() + " " +
                selectedVehicle.getModel());


        System.out.print("Would you like to buy or lease? (S/L): ");
        String contractType = scanner.nextLine().trim().toUpperCase();

        if (contractType.equals("L")) {

            int currentYear = java.time.LocalDate.now().getYear();
            int vehicleAge = currentYear - selectedVehicle.getYear();

            if (vehicleAge > 3) {
                System.out.println("Vehicles older than 3 years cannot be leased.");
                return;
            }

        } else if (!contractType.equals("S")) {

            System.out.println("Invalid contract type.");
            return;
        }
        String date = java.time.LocalDate.now()
                .format(java.time.format.DateTimeFormatter.BASIC_ISO_DATE);

        Contract contract;

        if (contractType.equals("S")) {

            System.out.print("Would you like to finance? (Y/N): ");
            String financeChoice = scanner.nextLine().trim().toUpperCase();

            boolean finance = financeChoice.equals("Y");

            contract = new SalesContract(
                    date, customerName, customerEmail, selectedVehicle, finance
            );

        } else {

            contract = new LeaseContract(
                    date, customerName, customerEmail, selectedVehicle
            );
        }

        System.out.printf("Total Price: $%.2f%n", contract.getTotalPrice());
        System.out.printf("Monthly Payment: $%.2f%n", contract.getMonthlyPayment());


        ContractDataManager contractManager = new ContractDataManager();

        contractManager.saveContract(contract);

        dealership.removeVehicle(selectedVehicle);

        DealershipFileManager fileManager = new DealershipFileManager();

        fileManager.saveDealership(dealership);

        System.out.println("Contract saved and vehicle removed from inventory!");
    }




}


package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.io.BufferedWriter;
import java.io.FileWriter;

public class DealershipFileManager {

    public Dealership getDealership() {

        try (BufferedReader reader = new BufferedReader(
                new FileReader("src/main/resources/inventory.csv"))) {

            // Reads dealerships information
            String dealershipInfo = reader.readLine();

            String[] dealershipData = dealershipInfo.split("\\|");

            Dealership dealership = new Dealership(
                    dealershipData[0],
                    dealershipData[1],
                    dealershipData[2]
            );

            // Read vehicle information
            String vehicleInfo;

            while ((vehicleInfo = reader.readLine()) != null) {

                String[] vehicleData = vehicleInfo.split("\\|");

                // Create a new Vehicle object
                Vehicle vehicle = new Vehicle(
                        Integer.parseInt(vehicleData[0]),
                        Integer.parseInt(vehicleData[1]),
                        vehicleData[2],
                        vehicleData[3],
                        vehicleData[4],
                        vehicleData[5],
                        Integer.parseInt(vehicleData[6]),
                        new BigDecimal(vehicleData[7])
                );

                // Add vehicles to dealership inventory
                dealership.addVehicle(vehicle);
            }

            return dealership;

        } catch (IOException e) {
            e.printStackTrace();
        }

        return null;
    }

    public void saveDealership(Dealership dealership) {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter("src/main/resources/inventory.csv"))) {

            writer.write(
                    dealership.getName() + "|" +
                            dealership.getAddress() + "|" +
                            dealership.getNumber()
            );

            writer.newLine();

            for (Vehicle vehicle : dealership.getAllVehicles()) {

                writer.write(
                        vehicle.getVin() + "|" +
                                vehicle.getYear() + "|" +
                                vehicle.getMake() + "|" +
                                vehicle.getModel() + "|" +
                                vehicle.getBodyStyle() + "|" +
                                vehicle.getColor() + "|" +
                                vehicle.getOdometer() + "|" +
                                vehicle.getPrice()
                );

                writer.newLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

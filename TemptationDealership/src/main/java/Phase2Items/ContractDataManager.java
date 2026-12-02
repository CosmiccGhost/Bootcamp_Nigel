package Phase2Items;


import org.example.Vehicle;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class ContractDataManager {

    public void saveContract(Contract contract) {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter("src/main/resources/contracts.csv", true))) {

            Vehicle vehicle = contract.getVehicleSold();

            String contractInfo =
                    contract.getDate() + "|" +
                            contract.getCustomerName() + "|" +
                            contract.getCustomerEmail() + "|" +
                            vehicle.getVin() + "|" +
                            vehicle.getYear() + "|" +
                            vehicle.getMake() + "|" +
                            vehicle.getModel() + "|" +
                            vehicle.getBodyStyle() + "|" +
                            vehicle.getColor() + "|" +
                            vehicle.getOdometer() + "|" +
                            vehicle.getPrice();

            if (contract instanceof SalesContract) {

                SalesContract sale = (SalesContract) contract;

                writer.write(
                        "SALE|" + contractInfo + "|" +
                                sale.getSalesTax() + "|" +
                                sale.getRecordingFee() + "|" +
                                sale.getProcessingFee() + "|" +
                                sale.getTotalPrice() + "|" +
                                (sale.isFinance() ? "YES" : "NO") + "|" +
                                sale.getMonthlyPayment()
                );

                writer.newLine();
            } else if (contract instanceof LeaseContract) {

                LeaseContract lease = (LeaseContract) contract;

                writer.write(
                        "LEASE|" + contractInfo + "|" +
                                lease.getExpectedEndingValue() + "|" +
                                lease.getLeaseFee() + "|" +
                                lease.getTotalPrice() + "|" +
                                lease.getMonthlyPayment()
                );

                writer.newLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
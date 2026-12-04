package org.example;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;


public class ReceiptManager {

    private String receiptFolder = "receipts";

    private String orderHistoryFile = "src/main/resources/orders.csv";

    public boolean saveReceipt(Order order) {

        File folder = new File(receiptFolder);

        if (!folder.exists()) {
            folder.mkdirs();
        }

        String timestamp = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));

        String fileName = receiptFolder + "/" + timestamp + ".txt";

        try (BufferedWriter writer = Files.newBufferedWriter(
                Path.of(fileName),
                StandardOpenOption.CREATE_NEW,
                StandardOpenOption.WRITE)) {

            writer.write(order.getOrderDetails());

        } catch (IOException e) {

            System.out.println("Error saving receipt.");
            return false;
        }

        System.out.println(Animations.GREEN +
                "[ OK ] Receipt saved successfully!"
                + Animations.RESET);

        System.out.println("Receipt location: "
                + new File(fileName).getAbsolutePath());

        saveOrderHistory(order, timestamp);

        return true;
    }

    public void saveOrderHistory(Order order, String orderID) {

        LocalDateTime now = LocalDateTime.parse(
                orderID,
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));

        String date = now.format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        String time = now.format(
                DateTimeFormatter.ofPattern("HH:mm:ss"));

        StringBuilder items = new StringBuilder();

        for (MenuItem item : order.getItems()) {

            if (items.length() > 0) {
                items.append("; ");
            }

            items.append(item.getDescription()
                    .replace("\n", " ")
                    .replace("\r", ""));
        }

        String itemDetails = items.toString().replace("\"", "\"\"");

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(orderHistoryFile, true))) {

            writer.write(orderID + ","
                    + date + ","
                    + time + ","
                    + "\"" + itemDetails + "\","
                    + order.getTotal());

            writer.newLine();

            System.out.println(Animations.GREEN +
                    "[ OK ] Order history saved successfully!"
                    + Animations.RESET);

            System.out.println("CSV location: "
                    + new File(orderHistoryFile).getAbsolutePath());

        } catch (IOException e) {

            System.out.println("Error saving order history: "
                    + e.getMessage());
        }
    }


}